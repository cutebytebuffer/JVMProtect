package cute.bytebuffer.passes;

import cute.bytebuffer.core.TransformationContext;

public abstract class Pass {
    private final String id;

    protected Pass(String id) {
        this.id = id;
    }

    public final String getId() {
        return id;
    }

    public String getName() {
        return getClass().getSimpleName();
    }

    public abstract void apply(TransformationContext context);
}
