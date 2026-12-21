package cute.bytebuffer.io;

import cute.bytebuffer.core.ClassHierarchy;
import cute.bytebuffer.core.ClassPool;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

public class JarWriter {

    public static void write(ClassPool pool, Path outputPath) {
        write(pool, outputPath, false);
    }

    private static JarEntry entry(String name, boolean reproducible) {
        JarEntry entry = new JarEntry(name);
        if (reproducible) entry.setTime(0L);
        return entry;
    }

    public static void write(ClassPool pool, Path outputPath, boolean reproducible) {
        ClassHierarchy hierarchy = new ClassHierarchy(pool);
        try (JarOutputStream jar = new JarOutputStream(Files.newOutputStream(outputPath))) {
            for (ClassNode node : pool.classes()) {
                ClassWriter writer = new FrameClassWriter(ClassWriter.COMPUTE_FRAMES, hierarchy);
                node.accept(writer);

                jar.putNextEntry(entry(node.name + ".class", reproducible));
                jar.write(writer.toByteArray());
                jar.closeEntry();
            }

            for (Map.Entry<String, byte[]> resource : pool.resources().entrySet()) {
                jar.putNextEntry(entry(resource.getKey(), reproducible));
                jar.write(resource.getValue());
                jar.closeEntry();
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
