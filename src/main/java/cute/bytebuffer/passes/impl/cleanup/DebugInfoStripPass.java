package cute.bytebuffer.passes.impl.cleanup;

import cute.bytebuffer.core.TransformationContext;
import cute.bytebuffer.passes.Pass;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Iterator;

public class DebugInfoStripPass extends Pass {

    public DebugInfoStripPass() {
        super("debugInfoStrip");
    }

    @Override
    public void apply(TransformationContext context) {
        var settings = context.configuration().passes().debugInfoStrip();
        for (ClassNode classNode : context.includedClasses()) {
            if (settings.removeSourceFile()) {
                classNode.sourceFile = null;
                classNode.sourceDebug = null;
            }

            for (MethodNode methodNode : classNode.methods) {
                if (context.exclusions().isMethodExcluded(classNode, methodNode)) continue;
                if (settings.removeLocalVariables()) methodNode.localVariables = null;
                if (!settings.removeLineNumbers()) continue;

                Iterator<AbstractInsnNode> it = methodNode.instructions.iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof LineNumberNode) {
                        it.remove();
                    }
                }
            }
        }
    }
}
