package cute.bytebuffer.util;

import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;

import static org.objectweb.asm.Opcodes.*;

public final class InsnUtil {

    private InsnUtil() {}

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
}
