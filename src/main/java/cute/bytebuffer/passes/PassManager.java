package cute.bytebuffer.passes;

import cute.bytebuffer.core.TransformationContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class PassManager {
    private static final Logger log = LoggerFactory.getLogger(PassManager.class);

    private final List<Pass> passes = new ArrayList<>();

    public List<Pass> getPasses() {
        return List.copyOf(passes);
    }

    public void addPass(Pass pass) {
        passes.add(Objects.requireNonNull(pass));
    }

    public void applyPasses(TransformationContext context) {
        for (Pass pass : passes) {
            pass.apply(context);
            log.info("Applied {} to classpool.", pass.getName());
        }
    }
}
