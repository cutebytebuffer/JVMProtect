package cute.bytebuffer.passes;

import cute.bytebuffer.core.ClassPool;
import org.objectweb.asm.tree.ClassNode;

public abstract class Pass {


    protected final String name;

    public Pass(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void apply(ClassPool classPool);

}
