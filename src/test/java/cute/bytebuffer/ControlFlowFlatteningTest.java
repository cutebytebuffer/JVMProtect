package cute.bytebuffer;

import cute.bytebuffer.annotation.Keep;
import cute.bytebuffer.config.Configuration;
import cute.bytebuffer.config.ConfigurationLoader;
import cute.bytebuffer.io.JarReader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.objectweb.asm.Opcodes.*;

class ControlFlowFlatteningTest {
    @TempDir Path temp;
    private static final String OWNER = Type.getInternalName(Example.class);

    public static class Example {
        public static long sum(int n) {
            long total = 0;
            for (int i = 0; i < n; i++) {
                if (i % 3 == 0) continue;
                total += i * 2L;
                if (total > 200) break;
            }
            return total;
        }

        public static int classify(int n) {
            String label = n < 0 ? "negative" : "positive";
            switch (n) {
                case -4: return 100;
                case 0: return 0;
                case 99: throw new IllegalArgumentException(label);
                default: return label.length() + n;
            }
        }

        public static double scale(double value) {
            float factor = 1.5f;
            double result = value * factor;
            return result + 1;
        }

        public static int handled(int n) {
            try { return 100 / n; }
            catch (ArithmeticException e) { return -1; }
        }

        public static int reusedSlot(int n) {
            if (n > 0) {
                String text = Integer.toString(n);
                return text.length();
            }
            int magnitude = -n;
            return magnitude + 1;
        }

        @Keep public static int kept(int n) { return n < 0 ? -1 : 1; }
        public static int excluded(int n) { return n < 0 ? -1 : 1; }
    }

    private Path transform(String name, boolean enabled) throws IOException {
        Path input = temp.resolve("example.jar");
        try (var jar = new JarOutputStream(Files.newOutputStream(input));
             var in = Example.class.getResourceAsStream("/" + OWNER + ".class")) {
            jar.putNextEntry(new JarEntry(OWNER + ".class"));
            assertNotNull(in);
            in.transferTo(jar);
        }
        Path settings = Files.writeString(temp.resolve("config.json"), """
                {"seed":42,"exclusions":["%s#excluded(I)I"],"passes":{
                  "classRename":{"enabled":false},"memberRename":{"enabled":false},
                  "controlFlowFlattening":{"enabled":%s}}}
                """.formatted(OWNER, enabled));
        Path output = temp.resolve(name);
        new JVMProtect().runConfigured(input, output, new ConfigurationLoader().load(settings));
        return output;
    }

    private boolean hasDispatcher(ClassNode owner, String name) {
        var method = owner.methods.stream().filter(m -> m.name.equals(name)).findFirst().orElseThrow();
        for (AbstractInsnNode insn : method.instructions) {
            if (!(insn instanceof TableSwitchInsnNode table) || table.labels.size() < 2) continue;
            for (AbstractInsnNode candidate : method.instructions) {
                if (candidate instanceof JumpInsnNode jump && jump.getOpcode() == GOTO
                        && method.instructions.indexOf(jump.label) < method.instructions.indexOf(table)
                        && method.instructions.indexOf(jump) > method.instructions.indexOf(table)) return true;
            }
        }
        return false;
    }

    @Test
    void respectsSettingsExclusionsAndSeed() throws IOException {
        assertFalse(Configuration.defaults().passes().controlFlowFlattening().enabled());
        var disabled = JarReader.read(transform("off.jar", false)).findClass(OWNER);
        assertFalse(hasDispatcher(disabled, "sum"));
        Path first = transform("on.jar", true);
        assertArrayEquals(Files.readAllBytes(first), Files.readAllBytes(transform("again.jar", true)));
        var owner = JarReader.read(first).findClass(OWNER);
        for (String name : new String[]{"sum", "classify", "scale"}) {
            assertTrue(hasDispatcher(owner, name), name);
        }
        for (String name : new String[]{"<init>", "<clinit>", "handled", "reusedSlot", "kept", "excluded"}) {
            assertFalse(hasDispatcher(owner, name), name);
        }
    }

    @Test
    void transformedJarRunsWithOtherPasses() throws Exception {
        Path jar = transform("output.jar", true);
        try (var loader = new URLClassLoader(new URL[]{jar.toUri().toURL()}, null)) {
            Class<?> type = loader.loadClass(Example.class.getName());
            var sum = type.getMethod("sum", int.class);
            var classify = type.getMethod("classify", int.class);
            for (int n : new int[]{-7, -4, 0, 1, 3, 10, 100}) {
                assertEquals(Example.sum(n), sum.invoke(null, n));
                assertEquals(Example.classify(n), classify.invoke(null, n));
            }
            var error = assertThrows(InvocationTargetException.class,
                    () -> classify.invoke(null, 99));
            assertInstanceOf(IllegalArgumentException.class, error.getCause());
            assertEquals("positive", error.getCause().getMessage());
            assertEquals(Example.scale(-3.75), type.getMethod("scale", double.class).invoke(null, -3.75));
        }
    }
}
