package cute.bytebuffer.passes.impl.flow;

import cute.bytebuffer.core.TransformationContext;
import cute.bytebuffer.passes.Pass;
import cute.bytebuffer.util.ClassNodeUtil;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Random;

import static cute.bytebuffer.util.InsnUtil.pushInt;
import static org.objectweb.asm.Opcodes.*;

public class OpaquePredicatePass extends Pass {

    private static final String OP_FIELD = "op";

    public OpaquePredicatePass() {
        super("opaquePredicate");
    }

    @Override
    public void apply(TransformationContext context) {
        Random random = context.randomFor(getId());
        for (ClassNode classNode : context.includedClasses()) {
            if ((classNode.access & ACC_INTERFACE) != 0) {
                continue;
            }

            boolean wrapped = false;
            for (MethodNode methodNode : classNode.methods) {
                if (context.exclusions().isMethodExcluded(classNode, methodNode)) continue;
                if (!canWrap(methodNode)) {
                    continue;
                }
                methodNode.instructions.insert(guard(classNode.name));
                wrapped = true;
            }

            if (wrapped) {
                injectField(classNode, random);
            }
        }
    }

    private boolean canWrap(MethodNode methodNode) {
        if ((methodNode.access & (ACC_ABSTRACT | ACC_NATIVE)) != 0) {
            return false;
        }
        if (methodNode.instructions.size() == 0) {
            return false;
        }
        return !methodNode.name.equals("<init>") && !methodNode.name.equals("<clinit>");
    }

    private InsnList guard(String owner) {
        LabelNode realStart = new LabelNode();
        InsnList out = new InsnList();
        out.add(new FieldInsnNode(GETSTATIC, owner, OP_FIELD, "I"));
        out.add(new InsnNode(DUP));
        out.add(new InsnNode(ICONST_1));
        out.add(new InsnNode(IADD));
        out.add(new InsnNode(IMUL));
        out.add(new InsnNode(ICONST_1));
        out.add(new InsnNode(IAND));
        out.add(new JumpInsnNode(IFEQ, realStart));
        out.add(new InsnNode(ACONST_NULL));
        out.add(new InsnNode(ATHROW));
        out.add(realStart);
        return out;
    }

    private void injectField(ClassNode classNode, Random random) {
        classNode.fields.add(new FieldNode(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, OP_FIELD, "I", null, null));

        MethodNode clinit = ClassNodeUtil.findOrCreateClinit(classNode);
        InsnList init = new InsnList();
        init.add(pushInt(random.nextInt()));
        init.add(new FieldInsnNode(PUTSTATIC, classNode.name, OP_FIELD, "I"));
        clinit.instructions.insert(init);
    }
}
