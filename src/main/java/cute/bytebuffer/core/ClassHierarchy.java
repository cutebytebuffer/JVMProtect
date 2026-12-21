package cute.bytebuffer.core;

import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static cute.bytebuffer.util.ClassNodeUtil.supertypes;


public final class ClassHierarchy {

    private final ClassPool pool;
    private final Map<String, Set<String>> allSupersCache = new HashMap<>();
    private final Map<String, Set<String>> libSigCache = new HashMap<>();

    public ClassHierarchy(ClassPool pool) {
        this.pool = pool;
    }

    public void invalidate() {
        allSupersCache.clear();
        libSigCache.clear();
    }

    public String commonSuperClass(String type1, String type2) {
        if (type1.equals(type2)) {
            return type1;
        }

        Set<String> ancestors = new HashSet<>();
        for (String t = type1; t != null; t = superNameOf(t)) {
            ancestors.add(t);
        }
        for (String t = type2; t != null; t = superNameOf(t)) {
            if (ancestors.contains(t)) {
                return t;
            }
        }
        return "java/lang/Object";
    }

    private String superNameOf(String internalName) {
        ClassNode node = pool.findClass(internalName);
        if (node != null) {
            return node.superName;
        }
        try {
            Class<?> clazz = Class.forName(internalName.replace('/', '.'), false, getClass().getClassLoader());
            Class<?> superClass = clazz.getSuperclass();
            return superClass == null ? null : superClass.getName().replace('.', '/');
        } catch (Throwable t) {
            return null;
        }
    }

    public boolean maybeLibraryMethod(String internalName, String signature) {
        Set<String> sigs = librarySignatures(internalName);
        return sigs == null || sigs.contains(signature);
    }

    private Set<String> librarySignatures(String internalName) {
        if (libSigCache.containsKey(internalName)) {
            return libSigCache.get(internalName);
        }
        Set<String> sigs;
        try {
            Class<?> clazz = Class.forName(internalName.replace('/', '.'), false, getClass().getClassLoader());
            sigs = new HashSet<>();
            collectReflectively(clazz, sigs);
        } catch (Throwable t) {
            sigs = null;
        }
        libSigCache.put(internalName, sigs);
        return sigs;
    }

    private void collectReflectively(Class<?> clazz, Set<String> out) {
        if (clazz == null) {
            return;
        }
        for (Method method : clazz.getDeclaredMethods()) {
            int mods = method.getModifiers();
            if (Modifier.isPrivate(mods) || Modifier.isStatic(mods)) {
                continue;
            }
            out.add(method.getName() + Type.getMethodDescriptor(method));
        }
        collectReflectively(clazz.getSuperclass(), out);
        for (Class<?> iface : clazz.getInterfaces()) {
            collectReflectively(iface, out);
        }
    }

    public Set<String> allSupers(ClassNode classNode) {
        Set<String> cached = allSupersCache.get(classNode.name);
        if (cached != null) {
            return cached;
        }
        Set<String> result = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>(supertypes(classNode));
        while (!queue.isEmpty()) {
            String type = queue.poll();
            if (!result.add(type)) {
                continue;
            }
            ClassNode node = pool.findClass(type);
            if (node != null) {
                queue.addAll(supertypes(node));
            }
        }
        result = Collections.unmodifiableSet(result);
        allSupersCache.put(classNode.name, result);
        return result;
    }
}
