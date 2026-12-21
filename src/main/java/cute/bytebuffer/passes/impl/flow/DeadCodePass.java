package cute.bytebuffer.passes.impl.flow;

import cute.bytebuffer.core.TransformationContext;
import cute.bytebuffer.passes.Pass;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Random;

import static cute.bytebuffer.util.InsnUtil.pushInt;
import static org.objectweb.asm.Opcodes.*;

public class DeadCodePass extends Pass {

    public DeadCodePass() {
        super("deadCode");
    }

    @Override
    public void apply(TransformationContext context) {
        Random random = context.randomFor(getId());
        var settings = context.configuration().passes().deadCode();
        for (ClassNode classNode : context.includedClasses()) {
            if ((classNode.access & ACC_INTERFACE) != 0) {
                continue;
            }

            for (MethodNode methodNode : classNode.methods) {
                if (context.exclusions().isMethodExcluded(classNode, methodNode)) continue;
                if ((methodNode.access & (ACC_ABSTRACT | ACC_NATIVE)) != 0) {
                    continue;
                }
                if (methodNode.instructions.size() == 0) {
                    continue;
                }

                rewriteMethod(methodNode, random, settings.insertChance());
            }
        }
    }

    private void rewriteMethod(MethodNode methodNode, Random random, double insertChance) {
        for (AbstractInsnNode insn : methodNode.instructions.toArray()) {
            if (insn.getOpcode() < 0) {
                continue;
            }
            if (random.nextDouble() >= insertChance) {
                continue;
            }

            methodNode.instructions.insertBefore(insn, junkPair(random));
            methodNode.maxStack = Math.max(methodNode.maxStack, 1);
        }
    }

    private InsnList junkPair(Random random) {
        InsnList out = new InsnList();
        out.add(pushInt(random.nextInt()));
        out.add(new InsnNode(POP));
        return out;
    }
}
