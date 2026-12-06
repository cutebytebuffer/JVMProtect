package cute.bytebuffer.utils;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.*;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.HashSet;
import java.util.Set;

import static org.objectweb.asm.Opcodes.*;

public class ClassNodeUtil {


    public static AbstractInsnNode pushInt(int value) {
        if (value >= -1 && value <= 5) {
            return new InsnNode(ICONST_0 + value);
        }
        if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE) {
            return new IntInsnNode(BIPUSH, value);
        }
        if (value >= Short.MIN_VALUE && value <= Short.MAX_VALUE) {
            return new IntInsnNode(SIPUSH, value);
        }
        return new LdcInsnNode(value);
    }

    public static AbstractInsnNode pushLong(long value) {
        if (value == 0L || value == 1L) {
            return new InsnNode((int) (LCONST_0 + value));
        }
        return new LdcInsnNode(value);
    }

    public static Integer readIntConstant(AbstractInsnNode insn) {
        int op = insn.getOpcode();

        if (op >= ICONST_M1 && op <= ICONST_5) {
            return op - ICONST_0;
        }

        if (op == BIPUSH || op == SIPUSH) {
            return ((IntInsnNode) insn).operand;
        }

        if (op == LDC && ((LdcInsnNode) insn).cst instanceof Integer) {
            return (Integer) ((LdcInsnNode) insn).cst;
        }

        return null;
    }


    public static String readStringConstant(AbstractInsnNode insn) {
        if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String value) {
            return value;
        }
        return null;
    }

    public static Long readLongConstant(AbstractInsnNode insn) {
        int op = insn.getOpcode();
        if (op == LCONST_0) {
            return 0L;
        }
        if (op == LCONST_1) {
            return 1L;
        }
        if (op == LDC && ((LdcInsnNode) insn).cst instanceof Long value) {
            return value;
        }
        return null;
    }

    public static Float readFloatConstant(AbstractInsnNode insn) {
        int op = insn.getOpcode();
        if (op == FCONST_0) {
            return 0f;
        }
        if (op == FCONST_1) {
            return 1f;
        }
        if (op == FCONST_2) {
            return 2f;
        }
        if (op == LDC && ((LdcInsnNode) insn).cst instanceof Float value) {
            return value;
        }
        return null;
    }

    public static Double readDoubleConstant(AbstractInsnNode insn) {
        int op = insn.getOpcode();
        if (op == DCONST_0) {
            return 0d;
        }
        if (op == DCONST_1) {
            return 1d;
        }
        if (op == LDC && ((LdcInsnNode) insn).cst instanceof Double value) {
            return value;
        }
        return null;
    }

    public static ClassNode loadTemplate(String internalName) {
        try (InputStream in = ClassNodeUtil.class.getClassLoader()
                .getResourceAsStream(internalName + ".class")) {
            if (in == null) {
                throw new IllegalStateException("template missing: " + internalName);
            }
            ClassNode node = new ClassNode();
            new ClassReader(in.readAllBytes()).accept(node, 0);
            return node;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }


    public static boolean isEnum(ClassNode classNode) {
        return (classNode.access & ACC_ENUM) != 0 || "java/lang/Enum".equals(classNode.superName);
    }

    public static boolean isEnumConstant(FieldNode fieldNode) {
        return (fieldNode.access & ACC_ENUM) != 0 || fieldNode.name.equals("$VALUES");
    }

    public static boolean isCandidate(MethodNode methodNode) {
        return !methodNode.name.equals("<init>") && !methodNode.name.equals("<clinit>");
    }

    public static boolean isVirtual(MethodNode methodNode) {
        return (methodNode.access & (ACC_STATIC | ACC_PRIVATE)) == 0;
    }

    public static boolean isPrivate(MethodNode methodNode) {
        return (methodNode.access & ACC_PRIVATE) != 0;
    }

    public static String methodKey(String name, String desc) {
        return name + desc;
    }

    public static MethodNode findMethod(ClassNode classNode, String name, String desc) {
        for (MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals(name) && methodNode.desc.equals(desc)) {
                return methodNode;
            }
        }
        return null;
    }

    public static Set<String> supertypes(ClassNode node) {
        Set<String> result = new HashSet<>();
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
