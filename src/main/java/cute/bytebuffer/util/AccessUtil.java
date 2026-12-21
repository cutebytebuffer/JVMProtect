package cute.bytebuffer.util;

import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

import static org.objectweb.asm.Opcodes.ACC_ENUM;
import static org.objectweb.asm.Opcodes.ACC_PRIVATE;
import static org.objectweb.asm.Opcodes.ACC_STATIC;

public final class AccessUtil {

    private AccessUtil() {}

    public static boolean isEnum(ClassNode classNode) {
        return (classNode.access & ACC_ENUM) != 0 || "java/lang/Enum".equals(classNode.superName);
    }

    public static boolean isEnumConstant(FieldNode fieldNode) {
        return (fieldNode.access & ACC_ENUM) != 0 || fieldNode.name.equals("$VALUES");
    }

    public static boolean isVirtual(MethodNode methodNode) {
        return (methodNode.access & (ACC_STATIC | ACC_PRIVATE)) == 0;
    }

    public static boolean isPrivate(MethodNode methodNode) {
        return (methodNode.access & ACC_PRIVATE) != 0;
    }
}
