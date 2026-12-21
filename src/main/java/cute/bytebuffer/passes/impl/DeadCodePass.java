package cute.bytebuffer.passes.impl;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.passes.Pass;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Random;

import static cute.bytebuffer.utils.ClassNodeUtil.pushInt;
import static org.objectweb.asm.Opcodes.*;

public class DeadCodePass extends Pass {

    private static final double INSERT_CHANCE = 0.3;

    private final Random random = new Random();

    public DeadCodePass() {
        super("DeadCodePass");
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

            for (MethodNode methodNode : classNode.methods) {
                if ((methodNode.access & (ACC_ABSTRACT | ACC_NATIVE)) != 0) {
                    continue;
                }
                if (methodNode.instructions.size() == 0) {
                    continue;
                }

                rewriteMethod(methodNode);
            }
        }
    }

    private void rewriteMethod(MethodNode methodNode) {
        for (AbstractInsnNode insn : methodNode.instructions.toArray()) {
            if (insn.getOpcode() < 0) {
                continue;
            }
            if (random.nextDouble() >= INSERT_CHANCE) {
                continue;
            }

            methodNode.instructions.insertBefore(insn, junkPair());
            methodNode.maxStack = Math.max(methodNode.maxStack, 1);
        }
    }

    private InsnList junkPair() {
        InsnList out = new InsnList();
        out.add(pushInt(random.nextInt()));
        out.add(new InsnNode(POP));
        return out;
    }
}