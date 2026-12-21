package cute.bytebuffer.util;

import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.LinkedHashSet;
import java.util.Set;

import static org.objectweb.asm.Opcodes.ACC_STATIC;
import static org.objectweb.asm.Opcodes.RETURN;

public final class ClassNodeUtil {

    private ClassNodeUtil() {}

    public static MethodNode findMethod(ClassNode classNode, String name, String desc) {
        for (MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals(name) && methodNode.desc.equals(desc)) {
                return methodNode;
            }
        }
        return null;
    }

    public static Set<String> supertypes(ClassNode node) {
        Set<String> result = new LinkedHashSet<>();
        if (node.superName != null) {
            result.add(node.superName);
        }
        if (node.interfaces != null) {
            result.addAll(node.interfaces);
        }
        return result;
    }

    public static MethodNode findOrCreateClinit(ClassNode classNode) {
        for (MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals("<clinit>")) {
                return methodNode;
            }
        }

        MethodNode clinit = new MethodNode(ACC_STATIC, "<clinit>", "()V", null, null);
        clinit.instructions.add(new InsnNode(RETURN));
        classNode.methods.add(clinit);
        return clinit;
    }
}
