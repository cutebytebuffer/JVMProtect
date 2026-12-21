package cute.bytebuffer.core;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;

import java.util.HashSet;
import java.util.Set;


public class FrameClassWriter extends ClassWriter {

    private final ClassPool pool;

    public FrameClassWriter(int flags, ClassPool pool) {
        super(flags);
        this.pool = pool;
    }

    @Override
    protected String getCommonSuperClass(String type1, String type2) {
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
        ClassNode node = pool.classes.get(internalName);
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
}
