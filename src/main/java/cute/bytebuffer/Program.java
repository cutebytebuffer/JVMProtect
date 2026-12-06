package cute.bytebuffer;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.core.JarWriter;
import cute.bytebuffer.manager.PassManager;
import cute.bytebuffer.passes.impl.*;
import picocli.CommandLine;

import java.nio.file.Path;

@CommandLine.Command(
        name = "JvmProtect",
        description = "Java obfuscator",
        version = "1.0.0",
        mixinStandardHelpOptions = true
)
public class Program implements Runnable {

    PassManager passManager = new PassManager();

    @CommandLine.Parameters(index = "0", description = "Path to the input JAR file")
    private Path input;

    @CommandLine.Option(names = {"-excludepkg", "--excludepkg"}, description = "Package to exclude")
    private String exclude;

    @Override
    public void run() {
        ClassPool classPool = new ClassPool(input);

        if (exclude != null && !exclude.isBlank()) {
            for (String pkg : exclude.split(",")) {
                classPool.addExclusion(pkg.trim().replace('.', '/'));
            }
        }

        passManager.addPass(new StringObfuscationPass());
        passManager.addPass(new NumberXorPass());
        passManager.addPass(new OpaquePredicatePass());
        passManager.addPass(new DeadCodePass());
        passManager.addPass(new DebugInfoStripPass());
        passManager.addPass(new ClassRenamePass());
        passManager.addPass(new MethodFieldRenamePass());

        passManager.applyPasses(classPool);
        JarWriter.write(classPool, deriveOutputPath());
    }

    private Path deriveOutputPath() {
        String fileName = input.getFileName().toString();
        String base = fileName.endsWith(".jar") ? fileName.substring(0, fileName.length() - 4) : fileName;
        return input.resolveSibling(base + "-obf.jar");
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Program()).execute(args);
        System.exit(exitCode);
    }
}