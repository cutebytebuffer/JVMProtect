package cute.bytebuffer.core;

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
        try (JarOutputStream jar = new JarOutputStream(Files.newOutputStream(outputPath))) {
            for (ClassNode node : pool.classes.values()) {
                ClassWriter writer = new FrameClassWriter(ClassWriter.COMPUTE_FRAMES, pool);
                node.accept(writer);

                jar.putNextEntry(new JarEntry(node.name + ".class"));
                jar.write(writer.toByteArray());
                jar.closeEntry();
            }

            for (Map.Entry<String, byte[]> resource : pool.resources.entrySet()) {
                jar.putNextEntry(new JarEntry(resource.getKey()));
                jar.write(resource.getValue());
                jar.closeEntry();
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}