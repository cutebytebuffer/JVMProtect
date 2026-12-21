package cute.bytebuffer.util;

import org.objectweb.asm.tree.MethodNode;

public final class MethodNodeUtil {

    private MethodNodeUtil() {}

    public static boolean isCandidate(MethodNode methodNode) {
        return !methodNode.name.equals("<init>") && !methodNode.name.equals("<clinit>");
    }

    public static String methodKey(String name, String desc) {
        return name + desc;
    }
}
