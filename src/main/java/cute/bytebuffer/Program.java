package cute.bytebuffer;

import cute.bytebuffer.config.Configuration;
import cute.bytebuffer.config.ConfigurationLoader;
import picocli.CommandLine;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.Callable;

@CommandLine.Command(
        name = "JvmProtect",
        description = "Java obfuscator",
        version = "1.0.0",
        mixinStandardHelpOptions = true
)
public class Program implements Callable<Integer> {

    @CommandLine.Parameters(index = "0", arity = "0..1", description = "Path to the input JAR file")
    private Path input;

    @CommandLine.Option(names = {"-excludepkg", "--excludepkg"}, description = "Package to exclude")
    private String exclude;

    @CommandLine.Option(names = {"-c", "--config"}, description = "Read JSON settings or choose where to generate them")
    private Path config;

    @CommandLine.Option(names = "--generate-config", description = "Write default settings to config.json or --config")
    private boolean generateConfig;

    @CommandLine.Spec
    private CommandLine.Model.CommandSpec spec;

    @Override
    public Integer call() {
        var loader = new ConfigurationLoader();
        var cli = spec.commandLine();
        try {
            if (generateConfig) {
                if (input != null || exclude != null) {
                    throw new IllegalArgumentException("--generate-config accepts only --config <path>");
                }
                Path target = config == null ? Path.of("config.json") : config;
                loader.save(Configuration.defaults(), target);
                cli.getOut().println("Created " + target);
                return 0;
            }
            if (input == null || !Files.isRegularFile(input)) {
                throw new IllegalArgumentException("Provide an existing input JAR or use --generate-config");
            }
            Path output = deriveOutputPath();
            if (Files.exists(output) && (Files.isSameFile(input, output)
                    || (config != null && Files.isSameFile(config, output)))) {
                throw new IllegalArgumentException("Output would overwrite the input or configuration");
            }
            Configuration settings = config == null ? Configuration.defaults() : loader.load(config);
            new JVMProtect().runConfigured(input, output, settings.withExtraExclusions(exclude));
            return 0;
        } catch (FileAlreadyExistsException e) {
            cli.getErr().println("Refusing to overwrite " + e.getFile());
        } catch (IllegalArgumentException | IOException | UncheckedIOException e) {
            cli.getErr().println("Error: " + e.getMessage());
        }
        return 1;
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
