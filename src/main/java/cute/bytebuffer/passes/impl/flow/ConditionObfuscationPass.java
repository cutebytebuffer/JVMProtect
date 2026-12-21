package cute.bytebuffer.passes.impl.flow;

import cute.bytebuffer.core.TransformationContext;
import cute.bytebuffer.passes.Pass;
import cute.bytebuffer.util.ClassNodeUtil;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Random;

import static cute.bytebuffer.util.InsnUtil.pushInt;
import static org.objectweb.asm.Opcodes.*;

public class ConditionObfuscationPass extends Pass {

    private static final String MASK_FIELD = "condMask";

    public ConditionObfuscationPass() {
        super("conditionObfuscation");
    }

    @Override
    public void apply(TransformationContext context) {
        Random random = context.randomFor(getId());
        for (ClassNode classNode : context.includedClasses()) {
            if ((classNode.access & ACC_INTERFACE) != 0) {
                continue;
            }

            boolean masked = false;
            for (MethodNode methodNode : classNode.methods) {
                if (context.exclusions().isMethodExcluded(classNode, methodNode)) continue;
                if ((methodNode.access & (ACC_ABSTRACT | ACC_NATIVE)) != 0) {
                    continue;
                }
                if (methodNode.instructions.size() == 0) {
                    continue;
                }

                masked |= rewrite(classNode, methodNode);
            }

            if (masked) {
                injectField(classNode, random);
            }
        }
    }

    private boolean rewrite(ClassNode classNode, MethodNode methodNode) {
        boolean changed = false;
        for (AbstractInsnNode insn : methodNode.instructions.toArray()) {
            if (!(insn instanceof JumpInsnNode)) {
                continue;
            }
            JumpInsnNode jump = (JumpInsnNode) insn;

            InsnList replacement = rewriteJump(classNode.name, jump);
            if (replacement == null) {
                continue;
            }

            methodNode.instructions.insert(jump, replacement);
            methodNode.instructions.remove(jump);
            changed = true;
        }
        return changed;
    }

    private InsnList rewriteJump(String owner, JumpInsnNode jump) {
        switch (jump.getOpcode()) {
            case IFEQ:
            case IFNE:
                return rewriteZeroCompare(owner, jump);
            case IF_ICMPEQ:
            case IF_ICMPNE:
                return rewriteIntCompare(owner, jump);
            default:
                return null;
        }
    }

    private InsnList rewriteZeroCompare(String owner, JumpInsnNode jump) {
        InsnList out = new InsnList();
        out.add(mask(owner));
        out.add(new InsnNode(IXOR));
        out.add(new JumpInsnNode(jump.getOpcode(), jump.label));
        return out;
    }

    private InsnList rewriteIntCompare(String owner, JumpInsnNode jump) {
        int zeroOpcode = jump.getOpcode() == IF_ICMPEQ ? IFEQ : IFNE;
        InsnList out = new InsnList();
        out.add(new InsnNode(ISUB));
        out.add(mask(owner));
        out.add(new InsnNode(IXOR));
        out.add(new JumpInsnNode(zeroOpcode, jump.label));
        return out;
    }

    private InsnList mask(String owner) {
        InsnList out = new InsnList();
        out.add(new FieldInsnNode(GETSTATIC, owner, MASK_FIELD, "I"));
        out.add(new InsnNode(DUP));
        out.add(new InsnNode(ICONST_1));
        out.add(new InsnNode(IADD));
        out.add(new InsnNode(IMUL));
        out.add(new InsnNode(ICONST_1));
        out.add(new InsnNode(IAND));
        return out;
    }

    private void injectField(ClassNode classNode, Random random) {
        classNode.fields.add(new FieldNode(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, MASK_FIELD, "I", null, null));

        MethodNode clinit = ClassNodeUtil.findOrCreateClinit(classNode);
        InsnList init = new InsnList();
        init.add(pushInt(random.nextInt()));
        init.add(new FieldInsnNode(PUTSTATIC, classNode.name, MASK_FIELD, "I"));
        clinit.instructions.insert(init);
    }
}