package cute.bytebuffer.passes.impl;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.passes.Pass;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.Iterator;

public class DebugInfoStripPass extends Pass {


    public DebugInfoStripPass() {
        super("DebugInfoStripPass");
    }

    @Override
    public void apply(ClassPool classPool) {
        for (ClassNode classNode : classPool.classes.values()) {
          if (classPool.isExcluded(classNode.name)) {
              continue;
          }
          classNode.sourceFile = null;
          classNode.sourceDebug = null;

          for (MethodNode methodNode : classNode.methods) {
              methodNode.localVariables = null;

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
