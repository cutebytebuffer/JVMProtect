package cute.bytebuffer.passes.impl;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.passes.Pass;
import cute.bytebuffer.utils.ClassNodeUtil;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.ArrayList;
import java.util.Random;

import static cute.bytebuffer.utils.ClassNodeUtil.pushInt;
import static cute.bytebuffer.utils.ClassNodeUtil.readStringConstant;
import static org.objectweb.asm.Opcodes.INVOKESTATIC;

public class StringObfuscationPass extends Pass {

    private static final String TEMPLATE = "cute/bytebuffer/runtime/Decryptor";
    private static final String DESC = "(Ljava/lang/String;I)Ljava/lang/String;";

    private final Random random = new Random();

    public StringObfuscationPass() {
        super("StringObfuscationPass");
    }

    @Override
    public void apply(ClassPool classPool) {
        ClassNode decryptor = ClassNodeUtil.loadTemplate(TEMPLATE);
        String owner = decryptor.name;

        for (ClassNode classNode : new ArrayList<>(classPool.classes.values())) {
            if (classPool.isExcluded(classNode.name)) {
                continue;
            }
            for (MethodNode methodNode : classNode.methods) {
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

        classPool.classes.put(decryptor.name, decryptor);
    }



    private String encrypt(String value, int key) {
        char[] chars = value.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] ^= key;
        }
        return new String(chars);
    }
}
