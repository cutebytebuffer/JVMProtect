package cute.bytebuffer.passes.impl.flow;

import cute.bytebuffer.core.TransformationContext;
import cute.bytebuffer.passes.Pass;
import cute.bytebuffer.util.MethodNodeUtil;
import org.objectweb.asm.Label;
import org.objectweb.asm.commons.AnalyzerAdapter;
import org.objectweb.asm.commons.CodeSizeEvaluator;
import org.objectweb.asm.tree.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static cute.bytebuffer.util.InsnUtil.pushInt;
import static org.objectweb.asm.Opcodes.*;

public final class ControlFlowFlatteningPass extends Pass {

    public ControlFlowFlatteningPass() {
        super("controlFlowFlattening");
    }

    @Override
    public void apply(TransformationContext context) {
        Random random = context.randomFor(getId());
        for (ClassNode owner : context.includedClasses()) {
            for (MethodNode method : owner.methods) {
                if (!MethodNodeUtil.isCandidate(method) || context.exclusions().isMethodExcluded(owner, method)
                        || (method.access & (ACC_ABSTRACT | ACC_NATIVE)) != 0
                        || !method.tryCatchBlocks.isEmpty() || method.maxLocals >= 65535) {
                    continue;
                }
                flatten(owner.name, method, random);
            }
        }
    }

    private void flatten(String owner, MethodNode method, Random random) {
        var size = new CodeSizeEvaluator(null);
        var analyzer = new AnalyzerAdapter(owner, method.access, method.name, method.desc, size);
        int parameters = analyzer.locals.size();
        Object[] types = analyzer.locals.toArray(new Object[method.maxLocals]);
        List<AbstractInsnNode> starts = new ArrayList<>();


        for (AbstractInsnNode insn : method.instructions) {
            int op = insn.getOpcode();
            if (op == JSR || op == RET || op == MONITORENTER || op == MONITOREXIT) return;
            if (insn instanceof FrameNode frame && frame.type != F_NEW) return;
            if (op >= 0) {
                if (analyzer.stack == null) return;
                if (analyzer.stack.isEmpty()) starts.add(insn);
            }
            insn.accept(analyzer);
            if (op >= ISTORE && op <= ASTORE) {
                int slot = ((VarInsnNode) insn).var;
                Object type = analyzer.locals.get(slot);
                if (type instanceof Label || (types[slot] != null && !types[slot].equals(type))) return;
                types[slot] = type;
                if (op == LSTORE || op == DSTORE) {
                    if (types[slot + 1] != null && types[slot + 1] != TOP) return;
                    types[slot + 1] = TOP;
                }
            }
        }
        if (starts.size() < 2) return;

        if (size.getMaxSize() + 16L * starts.size() + 5L * (types.length - parameters) + 32 > 65535) return;
        var init = new InsnList();
        for (int i = parameters; i < types.length; i++) {
            Object type = types[i];
            if (type == null || type == TOP) continue;
            if (type == INTEGER) initialize(init, i, ICONST_0, ISTORE);
            else if (type == LONG) initialize(init, i, LCONST_0, LSTORE);
            else if (type == FLOAT) initialize(init, i, FCONST_0, FSTORE);
            else if (type == DOUBLE) initialize(init, i, DCONST_0, DSTORE);
            else initialize(init, i, ACONST_NULL, ASTORE);
        }
        method.instructions.insert(init);
        dispatch(method, starts, random);
    }

    private void initialize(InsnList init, int slot, int value, int store) {
        init.add(new InsnNode(value));
        init.add(new VarInsnNode(store, slot));
    }

    private void dispatch(MethodNode method, List<AbstractInsnNode> starts, Random random) {
        int state = method.maxLocals++;
        method.maxStack = Math.max(method.maxStack, 2);
        var head = new LabelNode();
        var invalid = new LabelNode();
        var cases = new LabelNode[starts.size()];
        List<Integer> ids = new ArrayList<>();
        for (int i = 0; i < cases.length; i++) {
            cases[i] = new LabelNode();
            ids.add(i);
        }
        Collections.shuffle(ids, random);


        for (int i = 0; i < starts.size(); i++) {
            int id = ids.get(i);
            var transition = new InsnList();
            transition.add(pushInt(id));
            transition.add(new VarInsnNode(ISTORE, state));
            if (i == 0) {
                transition.add(head);
                transition.add(new VarInsnNode(ILOAD, state));
                transition.add(new TableSwitchInsnNode(0, cases.length - 1, invalid, cases));
                transition.add(invalid);
                transition.add(new InsnNode(ACONST_NULL));
                transition.add(new InsnNode(ATHROW));
            } else {
                transition.add(new JumpInsnNode(GOTO, head));
            }
            transition.add(cases[id]);
            method.instructions.insertBefore(starts.get(i), transition);
        }

        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (insn instanceof FrameNode) method.instructions.remove(insn);
        }
    }
}
