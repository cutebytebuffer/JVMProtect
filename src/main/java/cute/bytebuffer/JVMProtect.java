package cute.bytebuffer;

import cute.bytebuffer.config.Configuration;
import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.core.TransformationContext;
import cute.bytebuffer.io.JarReader;
import cute.bytebuffer.io.JarWriter;
import cute.bytebuffer.passes.PassManager;
import cute.bytebuffer.passes.impl.cleanup.DebugInfoStripPass;
import cute.bytebuffer.passes.impl.constants.NumberXorPass;
import cute.bytebuffer.passes.impl.constants.StringObfuscationPass;
import cute.bytebuffer.passes.impl.flow.ConditionObfuscationPass;
import cute.bytebuffer.passes.impl.flow.ControlFlowFlatteningPass;
import cute.bytebuffer.passes.impl.flow.DeadCodePass;
import cute.bytebuffer.passes.impl.flow.OpaquePredicatePass;
import cute.bytebuffer.passes.impl.rename.ClassRenamePass;
import cute.bytebuffer.passes.impl.rename.MethodFieldRenamePass;

import java.nio.file.Path;

public final class JVMProtect {

    public void run(Path input, Path output, String exclude) {
        runConfigured(input, output, Configuration.defaults().withExtraExclusions(exclude));
    }

    public void runConfigured(Path input, Path output, Configuration config) {
        ClassPool classPool = JarReader.read(input);
        TransformationContext context = new TransformationContext(classPool, config);

        var options = config.passes();
        PassManager passes = new PassManager();

        if (options.controlFlowFlattening().enabled()) passes.addPass(new ControlFlowFlatteningPass());
        if (options.stringObfuscation().enabled()) passes.addPass(new StringObfuscationPass());
        if (options.numberXor().enabled()) passes.addPass(new NumberXorPass());
        if (options.opaquePredicate().enabled()) passes.addPass(new OpaquePredicatePass());
        if (options.deadCode().enabled()) passes.addPass(new DeadCodePass());
        if (options.debugInfoStrip().enabled()) passes.addPass(new DebugInfoStripPass());
        if (options.classRename().enabled()) passes.addPass(new ClassRenamePass());
        if (options.memberRename().enabled()) passes.addPass(new MethodFieldRenamePass());
        if (options.conditionObfuscation().enabled()) passes.addPass(new ConditionObfuscationPass());

        passes.applyPasses(context);
        JarWriter.write(classPool, output, config.seed() != null);
    }
}
