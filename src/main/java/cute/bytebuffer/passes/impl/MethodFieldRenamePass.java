package cute.bytebuffer.passes.impl;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.passes.Pass;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;

import static cute.bytebuffer.utils.ClassNodeUtil.findMethod;
import static cute.bytebuffer.utils.ClassNodeUtil.isCandidate;
import static cute.bytebuffer.utils.ClassNodeUtil.isEnum;
import static cute.bytebuffer.utils.ClassNodeUtil.isEnumConstant;
import static cute.bytebuffer.utils.ClassNodeUtil.isPrivate;
import static cute.bytebuffer.utils.ClassNodeUtil.isVirtual;
import static cute.bytebuffer.utils.ClassNodeUtil.methodKey;
import static cute.bytebuffer.utils.ClassNodeUtil.supertypes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MethodFieldRenamePass extends Pass {
    //Just lovely I know

    private static final Set<String> EXCLUDED_METHOD_NAMES = Set.of("<init>", "<clinit>", "main");
    private int counter = 0;
    private final Map<String, Map<String, String>> fieldMappings = new HashMap<>();
    private final Map<String, Map<String, String>> resolvedFields = new HashMap<>();
    private final Map<String, Map<String, String>> resolvedMethods = new HashMap<>();

    private final Map<String, Set<String>> allSupersCache = new HashMap<>();
    private final Map<String, Set<String>> libSigCache = new HashMap<>();

    private final UnionFind groups = new UnionFind();
    private final Set<String> blockedIds = new HashSet<>();
    private final Set<String> blockedRoots = new HashSet<>();
    private final Map<String, String> groupName = new HashMap<>();

    public MethodFieldRenamePass() {
        super("MethodFieldRenamePass");
    }

    @Override
    public void apply(ClassPool classPool) {
        collectFieldMappings(classPool);
        buildResolvedFields(classPool);
        analyzeMethods(classPool);
        resolveBlockedRoots();
        buildResolvedMethods(classPool);
        renameDeclarations(classPool);
        renameReferences(classPool);
    }

    private void collectFieldMappings(ClassPool classPool) {
        for (ClassNode classNode : classPool.classes.values()) {
            if (classPool.isExcluded(classNode.name)) {
                continue;
            }
            Map<String, String> fields = fieldMappings.computeIfAbsent(classNode.name, k -> new HashMap<>());
            for (FieldNode fieldNode : classNode.fields) {
                if (isEnumConstant(fieldNode)) {
                    continue;
                }
                fields.put(fieldNode.name, nextName());
            }
        }
    }

    private void buildResolvedFields(ClassPool classPool) {
        for (ClassNode classNode : classPool.classes.values()) {
            if (classPool.isExcluded(classNode.name)) {
                continue;
            }
            Map<String, String> visible = new HashMap<>();
            for (String superName : allSupers(classNode, classPool)) {
                if (classPool.isExcluded(superName)) {
                    continue;
                }
                Map<String, String> inherited = fieldMappings.get(superName);
                if (inherited != null) {
                    visible.putAll(inherited);
                }
            }
            Map<String, String> own = fieldMappings.get(classNode.name);
            if (own != null) {
                visible.putAll(own);
            }
            resolvedFields.put(classNode.name, visible);
        }
    }

    private void analyzeMethods(ClassPool classPool) {
        for (ClassNode classNode : classPool.classes.values()) {
            if (classPool.isExcluded(classNode.name)) {
                continue;
            }
            for (MethodNode methodNode : classNode.methods) {
                if (!isCandidate(methodNode)) {
                    continue;
                }
                String sig = methodKey(methodNode.name, methodNode.desc);
                String id = id(classNode.name, sig);
                groups.find(id);

                if (isBlocked(classNode, methodNode, classPool)) {
                    blockedIds.add(id);
                }

                if (!isVirtual(methodNode)) {
                    continue;
                }

                for (String superName : allSupers(classNode, classPool)) {
                    if (classPool.isExcluded(superName)) {
                        continue;
                    }
                    ClassNode superNode = classPool.classes.get(superName);
                    if (superNode != null && declaresVirtual(superNode, methodNode.name, methodNode.desc)) {
                        groups.union(id, id(superName, sig));
                    }
                }
            }
        }
    }

    private void resolveBlockedRoots() {
        for (String id : blockedIds) {
            blockedRoots.add(groups.find(id));
        }
    }

    private void buildResolvedMethods(ClassPool classPool) {
        for (ClassNode classNode : classPool.classes.values()) {
            if (classPool.isExcluded(classNode.name)) {
                continue;
            }
            Map<String, String> visible = new HashMap<>();

            for (String superName : allSupers(classNode, classPool)) {
                if (classPool.isExcluded(superName)) {
                    continue;
                }
                ClassNode superNode = classPool.classes.get(superName);
                if (superNode == null) {
                    continue;
                }
                for (MethodNode methodNode : superNode.methods) {
                    if (!isCandidate(methodNode) || isPrivate(methodNode)) {
                        continue;
                    }
                    putName(visible, superName, methodNode);
                }
            }

            for (MethodNode methodNode : classNode.methods) {
                if (isCandidate(methodNode)) {
                    putName(visible, classNode.name, methodNode);
                }
            }

            resolvedMethods.put(classNode.name, visible);
        }
    }

    private void putName(Map<String, String> target, String owner, MethodNode methodNode) {
        String sig = methodKey(methodNode.name, methodNode.desc);
        String root = groups.find(id(owner, sig));
        if (blockedRoots.contains(root)) {
            return;
        }
        target.put(sig, groupName.computeIfAbsent(root, k -> nextName()));
    }

    private void renameDeclarations(ClassPool classPool) {
        for (ClassNode classNode : classPool.classes.values()) {
            if (classPool.isExcluded(classNode.name)) {
                continue;
            }
            Map<String, String> fields = fieldMappings.get(classNode.name);
            for (FieldNode fieldNode : classNode.fields) {
                String newName = fields.get(fieldNode.name);
                if (newName != null) {
                    fieldNode.name = newName;
                }
            }

            Map<String, String> methods = resolvedMethods.get(classNode.name);
            for (MethodNode methodNode : classNode.methods) {
                String newName = methods.get(methodKey(methodNode.name, methodNode.desc));
                if (newName != null) {
                    methodNode.name = newName;
                }
            }
        }
    }

    private void renameReferences(ClassPool classPool) {
        for (ClassNode classNode : classPool.classes.values()) {
            for (MethodNode methodNode : classNode.methods) {
                for (AbstractInsnNode insn : methodNode.instructions) {
                    if (insn instanceof FieldInsnNode) {
                        renameFieldReference((FieldInsnNode) insn);
                    } else if (insn instanceof MethodInsnNode) {
                        renameMethodReference((MethodInsnNode) insn);
                    } else if (insn instanceof InvokeDynamicInsnNode) {
                        renameInvokeDynamic((InvokeDynamicInsnNode) insn);
                    }
                }
            }
        }
    }

    private void renameFieldReference(FieldInsnNode fieldInsn) {
        Map<String, String> fields = resolvedFields.get(fieldInsn.owner);
        if (fields == null) {
            return;
        }
        String newName = fields.get(fieldInsn.name);
        if (newName != null) {
            fieldInsn.name = newName;
        }
    }

    private void renameMethodReference(MethodInsnNode methodInsn) {
        Map<String, String> methods = resolvedMethods.get(methodInsn.owner);
        if (methods == null) {
            return;
        }
        String newName = methods.get(methodKey(methodInsn.name, methodInsn.desc));
        if (newName != null) {
            methodInsn.name = newName;
        }
    }

    private void renameInvokeDynamic(InvokeDynamicInsnNode indy) {
        Object[] args = indy.bsmArgs;
        for (int i = 0; i < args.length; i++) {
            if (!(args[i] instanceof Handle)) {
                continue;
            }
            Handle handle = (Handle) args[i];
            Map<String, String> methods = resolvedMethods.get(handle.getOwner());
            if (methods == null) {
                continue;
            }
            String newName = methods.get(methodKey(handle.getName(), handle.getDesc()));
            if (newName == null) {
                continue;
            }
            args[i] = new Handle(handle.getTag(), handle.getOwner(), newName,
                    handle.getDesc(), handle.isInterface());
        }
    }

    private boolean isBlocked(ClassNode classNode, MethodNode methodNode, ClassPool classPool) {
        if (EXCLUDED_METHOD_NAMES.contains(methodNode.name)) {
            return true;
        }
        if ((methodNode.access & Opcodes.ACC_NATIVE) != 0) {
            return true;
        }
        if (isEnum(classNode) && (methodNode.name.equals("values") || methodNode.name.equals("valueOf"))) {
            return true;
        }
        if (!isVirtual(methodNode)) {
            return false;
        }
        return isNameLocked(classNode, methodNode.name, methodNode.desc, classPool, new HashSet<>());
    }

    private boolean isNameLocked(ClassNode node, String name, String desc, ClassPool classPool, Set<String> seen) {
        for (String superName : supertypes(node)) {
            if (!seen.add(superName)) {
                continue;
            }
            ClassNode superNode = classPool.classes.get(superName);
            if (superNode == null) {
                if (maybeLibraryMethod(superName, name + desc)) {
                    return true;
                }
            } else if (classPool.isExcluded(superName)) {
                if (findMethod(superNode, name, desc) != null) {
                    return true;
                }
                if (isNameLocked(superNode, name, desc, classPool, seen)) {
                    return true;
                }
            } else if (isNameLocked(superNode, name, desc, classPool, seen)) {
                return true;
            }
        }
        return false;
    }

    private boolean maybeLibraryMethod(String internalName, String signature) {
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

    private Set<String> allSupers(ClassNode classNode, ClassPool classPool) {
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
            ClassNode node = classPool.classes.get(type);
            if (node != null) {
                queue.addAll(supertypes(node));
            }
        }
        allSupersCache.put(classNode.name, result);
        return result;
    }

    private boolean declaresVirtual(ClassNode classNode, String name, String desc) {
        MethodNode methodNode = findMethod(classNode, name, desc);
        return methodNode != null && isVirtual(methodNode);
    }

    private String id(String owner, String sig) {
        return owner + " " + sig;
    }

    private String nextName() {
        return "a" + Integer.toHexString(counter++);
    }

    private static final class UnionFind {
        private final Map<String, String> parent = new HashMap<>();

        String find(String x) {
            String root = parent.computeIfAbsent(x, k -> x);
            if (!root.equals(x)) {
                root = find(root);
                parent.put(x, root);
            }
            return root;
        }

        void union(String a, String b) {
            String ra = find(a);
            String rb = find(b);
            if (!ra.equals(rb)) {
                parent.put(ra, rb);
            }
        }
    }
}
