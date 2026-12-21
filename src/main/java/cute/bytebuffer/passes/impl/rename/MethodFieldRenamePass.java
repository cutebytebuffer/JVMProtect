package cute.bytebuffer.passes.impl.rename;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.core.TransformationContext;
import cute.bytebuffer.passes.Pass;
import org.objectweb.asm.Handle;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Map;

import static cute.bytebuffer.util.MethodNodeUtil.methodKey;

public final class MethodFieldRenamePass extends Pass {

    public MethodFieldRenamePass() {
        super("memberRename");
    }

    @Override
    public void apply(TransformationContext context) {
        ClassPool classPool = context.classPool();
        MemberMappings mappings = new MemberMappingAnalysis(context).analyze();
        renameDeclarations(context, mappings);
        renameReferences(classPool, mappings);
    }

    private void renameDeclarations(TransformationContext context, MemberMappings mappings) {
        for (ClassNode classNode : context.includedClasses()) {
            Map<String, String> fields = mappings.declaredFields().get(classNode.name);
            for (FieldNode fieldNode : classNode.fields) {
                String newName = fields.get(fieldNode.name);
                if (newName != null) {
                    fieldNode.name = newName;
                }
            }

            Map<String, String> methods = mappings.resolvedMethods().get(classNode.name);
            for (MethodNode methodNode : classNode.methods) {
                String newName = methods.get(methodKey(methodNode.name, methodNode.desc));
                if (newName != null) {
                    methodNode.name = newName;
                }
            }
        }
    }

    private void renameReferences(ClassPool classPool, MemberMappings mappings) {
        for (ClassNode classNode : classPool.classes()) {
            for (MethodNode methodNode : classNode.methods) {
                for (AbstractInsnNode insn : methodNode.instructions) {
                    if (insn instanceof FieldInsnNode) {
                        renameFieldReference((FieldInsnNode) insn, mappings);
                    } else if (insn instanceof MethodInsnNode) {
                        renameMethodReference((MethodInsnNode) insn, mappings);
                    } else if (insn instanceof InvokeDynamicInsnNode) {
                        renameInvokeDynamic((InvokeDynamicInsnNode) insn, mappings);
                    }
                }
            }
        }
    }

    private void renameFieldReference(FieldInsnNode fieldInsn, MemberMappings mappings) {
        Map<String, String> fields = mappings.resolvedFields().get(fieldInsn.owner);
        if (fields == null) {
            return;
        }
        String newName = fields.get(fieldInsn.name);
        if (newName != null) {
            fieldInsn.name = newName;
        }
    }

    private void renameMethodReference(MethodInsnNode methodInsn, MemberMappings mappings) {
        Map<String, String> methods = mappings.resolvedMethods().get(methodInsn.owner);
        if (methods == null) {
            return;
        }
        String newName = methods.get(methodKey(methodInsn.name, methodInsn.desc));
        if (newName != null) {
            methodInsn.name = newName;
        }
    }

    private void renameInvokeDynamic(InvokeDynamicInsnNode indy, MemberMappings mappings) {
        Object[] args = indy.bsmArgs;
        for (int i = 0; i < args.length; i++) {
            if (!(args[i] instanceof Handle)) {
                continue;
            }
            Handle handle = (Handle) args[i];
            Map<String, String> methods = mappings.resolvedMethods().get(handle.getOwner());
            if (methods == null) {
                continue;
            }
            String newName = methods.get(methodKey(handle.getName(), handle.getDesc()));
            if (newName == null) {
                continue;
            }
            args[i] = new Handle(handle.getTag(), handle.getOwner(), newName,
                    handle.getDesc(), handle.isInterface());
        }
    }
}
