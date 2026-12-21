package cute.bytebuffer.passes.impl;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.passes.Pass;
import cute.bytebuffer.utils.ClassNodeUtil;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Random;

import static cute.bytebuffer.utils.ClassNodeUtil.*;
import static org.objectweb.asm.Opcodes.*;

public class NumberXorPass extends Pass {

    private static final String SEED_FIELD = "seed";

    private final Random random = new Random();

    private int seed;
    private int mult;
    private int index;

    public NumberXorPass() {
        super("NumberXorPass");
    }

    @Override
    public void apply(ClassPool classPool) {
        for (ClassNode classNode : classPool.classes.values()) {
            if ((classNode.access & ACC_INTERFACE) != 0) {
                continue;
            }
            if (classPool.isExcluded(classNode.name)) {
                continue;
            }

            seed = random.nextInt();
            mult = random.nextInt() | 1;
            index = 1;
            boolean rewrote = false;

            for (MethodNode methodNode : classNode.methods) {
                InsnList insns = methodNode.instructions;

                for (AbstractInsnNode insn : insns.toArray()) {
                    InsnList replacement = encode(insn, classNode.name);
                    if (replacement == null) {
                        continue;
                    }

                    insns.insert(insn, replacement);
                    insns.remove(insn);
                    rewrote = true;
                }
            }

            if (rewrote) {
                injectSeed(classNode);
            }
        }
    }

    private InsnList encode(AbstractInsnNode insn, String owner) {
        Integer intValue = readIntConstant(insn);
        if (intValue != null) {
            int i = index++;
            InsnList out = new InsnList();
            out.add(pushInt(intValue ^ keyAt(i)));
            out.add(loadKey(owner, i));
            out.add(new InsnNode(IXOR));
            return out;
        }

        Long longValue = readLongConstant(insn);
        if (longValue != null) {
            int i = index++;
            return xorLongBits(longValue, owner, i, null);
        }

        Float floatValue = readFloatConstant(insn);
        if (floatValue != null) {
            int i = index++;
            InsnList out = new InsnList();
            out.add(pushInt(Float.floatToRawIntBits(floatValue) ^ keyAt(i)));
            out.add(loadKey(owner, i));
            out.add(new InsnNode(IXOR));
            out.add(new MethodInsnNode(INVOKESTATIC, "java/lang/Float", "intBitsToFloat", "(I)F", false));
            return out;
        }

        Double doubleValue = readDoubleConstant(insn);
        if (doubleValue != null) {
            int i = index++;
            return xorLongBits(Double.doubleToRawLongBits(doubleValue), owner, i,
                    new MethodInsnNode(INVOKESTATIC, "java/lang/Double", "longBitsToDouble", "(J)D", false));
        }

        return null;
    }

    private InsnList xorLongBits(long bits, String owner, int i, MethodInsnNode convert) {
        InsnList out = new InsnList();
        out.add(pushLong(bits ^ (long) keyAt(i)));
        out.add(loadKey(owner, i));
        out.add(new InsnNode(I2L));
        out.add(new InsnNode(LXOR));
        if (convert != null) {
            out.add(convert);
        }
        return out;
    }

    private int keyAt(int i) {
        return seed ^ (i * mult);
    }

    private InsnList loadKey(String owner, int i) {
        InsnList out = new InsnList();
        out.add(pushInt(i * mult));
        out.add(new FieldInsnNode(GETSTATIC, owner, SEED_FIELD, "I"));
        out.add(new InsnNode(IXOR));
        return out;
    }

    private void injectSeed(ClassNode classNode) {
        classNode.fields.add(new FieldNode(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, SEED_FIELD, "I", null, null));

        MethodNode clinit = ClassNodeUtil.findOrCreateClinit(classNode);
        InsnList init = new InsnList();
        init.add(pushInt(seed));
        init.add(new FieldInsnNode(PUTSTATIC, classNode.name, SEED_FIELD, "I"));
        clinit.instructions.insert(init);
    }


}
