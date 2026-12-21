package cute.bytebuffer.passes.impl.constants;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.core.TransformationContext;
import cute.bytebuffer.passes.Pass;
import cute.bytebuffer.util.TemplateLoader;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Random;

import static cute.bytebuffer.util.InsnUtil.pushInt;
import static cute.bytebuffer.util.InsnUtil.readStringConstant;
import static org.objectweb.asm.Opcodes.INVOKESTATIC;

public class StringObfuscationPass extends Pass {

    private static final String TEMPLATE = "cute/bytebuffer/runtime/Decryptor";
    private static final String DESC = "(Ljava/lang/String;I)Ljava/lang/String;";

    public StringObfuscationPass() {
        super("stringObfuscation");
    }

    @Override
    public void apply(TransformationContext context) {
        ClassPool classPool = context.classPool();
        Random random = context.randomFor(getId());
        ClassNode decryptor = TemplateLoader.loadTemplate(TEMPLATE);
        String owner = decryptor.name;

        for (ClassNode classNode : context.includedClasses()) {
            for (MethodNode methodNode : classNode.methods) {
                if (context.exclusions().isMethodExcluded(classNode, methodNode)) continue;
                InsnList insns = methodNode.instructions;

                for (AbstractInsnNode insn : insns.toArray()) {
                    String value = readStringConstant(insn);
                    if (value == null) {
                        continue;
                    }

                    int key = random.nextInt(Character.MAX_VALUE) + 1;

                    InsnList replacement = new InsnList();
                    replacement.add(new LdcInsnNode(encrypt(value, key)));
                    replacement.add(pushInt(key));
                    replacement.add(new MethodInsnNode(INVOKESTATIC, owner, "decrypt", DESC, false));

                    insns.insert(insn, replacement);
                    insns.remove(insn);
                }
            }
        }

        classPool.addClass(decryptor);
    }

    private String encrypt(String value, int key) {
        char[] chars = value.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] ^= key;
        }
        return new String(chars);
    }
}
