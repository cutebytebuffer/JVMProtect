package cute.bytebuffer;

import cute.bytebuffer.annotation.Keep;
import cute.bytebuffer.config.Configuration;
import cute.bytebuffer.config.ConfigurationLoader;
import cute.bytebuffer.io.JarReader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.objectweb.asm.tree.LineNumberNode;
import picocli.CommandLine;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

import static org.junit.jupiter.api.Assertions.*;

class ConfigurationTest {
    @TempDir Path temp;
    private final ConfigurationLoader loader = new ConfigurationLoader();

    private Path json(String content) throws IOException {
        return Files.writeString(temp.resolve("settings.json"), content);
    }

    private int execute(String... args) {
        var sink = new PrintWriter(new StringWriter());
        return new CommandLine(new Program()).setOut(sink).setErr(sink).execute(args);
    }

    @Test
    void generateOnceAndRoundTrip() throws IOException {
        Path config = temp.resolve("custom.json");
        assertEquals(0, execute("--generate-config", "--config", config.toString()));
        assertEquals(Configuration.defaults(), loader.load(config));
        Files.writeString(config, "{}");
        assertNotEquals(0, execute("--generate-config", "-c", config.toString()));
        assertEquals("{}", Files.readString(config));
        assertEquals(Configuration.defaults(), loader.load(config));
    }

    @Test
    void partialSettingsInheritDefaults() throws IOException {
        var settings = loader.load(json("""
                {"passes":{"deadCode":{"insertChance":0},"debugInfoStrip":{"removeLineNumbers":false}},
                 "exclusions":["demo.api"],"seed":42}
                """)).withExtraExclusions("demo.old, demo.more");
        assertEquals(42L, settings.seed());
        assertEquals(List.of("demo.api", "demo.old", "demo.more"), settings.exclusions());
        assertEquals(new Configuration.DeadCode(true, 0), settings.passes().deadCode());
        assertEquals(new Configuration.DebugInfo(true, false, true, true), settings.passes().debugInfoStrip());
        assertTrue(settings.passes().memberRename().enabled());
        assertThrows(UnsupportedOperationException.class, () -> settings.exclusions().clear());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "[]", "null", "{} {}", "{\"unknown\":1}", "{\"passes\":null}",
            "{\"exclusions\":[true]}", "{\"passes\":{\"classRename\":{\"enabled\":null}}}",
            "{\"passes\":{\"bad\":{}}}", "{\"passes\":{\"numberXor\":{\"enabled\":\"true\"}}}",
            "{\"passes\":{\"deadCode\":{\"insertChance\":1.5}}}",
            "{\"passes\":{\"classRename\":{\"removeSourceFile\":true}}}",
            "{\"exclusions\":[\"package..name\"]}", "{\"exclusions\":[\"demo.Main#run(V)V\"]}",
            "{\"seed\":2.5}", "{\"seed\":1,\"seed\":2}", "{\"seed\":9223372036854775808}"
    })
    void invalidConfigurationIsRejected(String input) throws IOException {
        Path file = json(input);
        assertThrows(IllegalArgumentException.class, () -> loader.load(file));
    }

    private Path fixture() throws IOException {
        Path jar = temp.resolve("input.jar");
        try (var out = new JarOutputStream(Files.newOutputStream(jar))) {
            for (Class<?> type : List.of(Sample.class, Kept.class)) {
                String name = type.getName().replace('.', '/') + ".class";
                out.putNextEntry(new JarEntry(name));
                try (var in = type.getResourceAsStream("/" + name)) {
                    assertNotNull(in);
                    in.transferTo(out);
                }
                out.closeEntry();
            }
        }
        return jar;
    }

    @Test
    void configuredCliAndLegacyExclusions() throws IOException {
        Path input = fixture();
        Path config = json("""
                {"passes":{"stringObfuscation":{"enabled":false},"classRename":{"enabled":false},
                "memberRename":{"enabled":false},"debugInfoStrip":{"removeLineNumbers":false}}}
                """);
        assertEquals(0, execute(input.toString(), "-c", config.toString()));
        Path output = temp.resolve("input-obf.jar");
        var pool = JarReader.read(output);
        assertEquals(2, pool.classes().size());
        var sample = pool.findClass("cute/bytebuffer/Sample");
        assertNull(sample.sourceFile);
        assertTrue(sample.methods.stream().flatMap(m -> Arrays.stream(m.instructions.toArray()))
                .anyMatch(LineNumberNode.class::isInstance));
        assertEquals(0, execute(input.toString(), "--excludepkg", "cute.bytebuffer"));
        assertNotNull(JarReader.read(output).findClass("cute/bytebuffer/Sample").sourceFile);
    }

    @Test
    void keepRulesSurviveClassAndDescriptorChanges() throws IOException {
        Path input = fixture();
        var config = loader.load(json("""
                {"exclusions":["cute.bytebuffer.Sample#value",
                  "cute.bytebuffer.Sample#echo(Lcute/bytebuffer/Sample;)Lcute/bytebuffer/Sample;"],
                 "seed":12345}
                """));
        Path first = temp.resolve("first.jar");
        Path second = temp.resolve("second.jar");
        var engine = new JVMProtect();
        engine.runConfigured(input, first, config);
        engine.runConfigured(input, second, config);
        assertArrayEquals(Files.readAllBytes(first), Files.readAllBytes(second));
        var pool = JarReader.read(first);
        assertNotNull(pool.findClass("cute/bytebuffer/Kept"));
        assertNull(pool.findClass("cute/bytebuffer/Sample"));
        var renamed = pool.classes().stream()
                .filter(c -> c.fields.stream().anyMatch(f -> f.name.equals("value")))
                .findFirst().orElseThrow();
        assertTrue(renamed.methods.stream().anyMatch(m -> m.name.equals("echo")
                && m.desc.equals("(L" + renamed.name + ";)L" + renamed.name + ";")));
        assertTrue(renamed.methods.stream().anyMatch(m -> m.name.equals("annotated")));
        assertTrue(renamed.fields.stream().anyMatch(f -> f.name.equals("marked")));
        assertFalse(renamed.methods.stream().anyMatch(m -> m.name.equals("changeMe")));
    }

    @Test
    void invalidConfigLeavesPreviousOutputAlone() throws IOException {
        Path output = temp.resolve("input-obf.jar");
        Files.writeString(output, "previous output");
        assertNotEquals(0, execute(fixture().toString(), "-c", json("{\"typo\":1}").toString()));
        assertEquals("previous output", Files.readString(output));
    }
}

class Sample {
    int value;
    @Keep int marked;
    @Keep String annotated() { return "test"; }
    Sample echo(Sample other) { return other; }
    int changeMe() { return value + 5; }
}

@Keep
class Kept {
    int test(Sample sample) { return sample.changeMe(); }
}
