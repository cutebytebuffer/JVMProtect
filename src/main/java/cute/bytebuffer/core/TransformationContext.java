package cute.bytebuffer.core;

import cute.bytebuffer.config.Configuration;
import org.objectweb.asm.tree.ClassNode;

import java.util.List;
import java.util.Random;

public record TransformationContext(ClassPool classPool, Configuration configuration,
                                    ClassHierarchy hierarchy, ExclusionManager exclusions) {

    public TransformationContext(ClassPool pool, Configuration config) {
        this(pool, config, new ClassHierarchy(pool), new ExclusionManager(pool, config.exclusions()));
    }

    public List<ClassNode> includedClasses() {
        return classPool.classes().stream()
                .filter(node -> !exclusions.isClassExcluded(node.name))
                .toList();
    }

    public Random randomFor(String passId) {
        Long seed = configuration.seed();
        return seed == null ? new Random() : new Random(seed ^ passId.hashCode());
    }
}
