package cute.bytebuffer.io;

import cute.bytebuffer.core.ClassPool;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.jar.JarFile;

public final class JarReader {

    private JarReader() {}

    public static ClassPool read(Path jarPath) {

        ClassPool pool = new ClassPool();
        try (JarFile jar = new JarFile(jarPath.toFile())) {
            var entries = jar.entries();
            while (entries.hasMoreElements()) {
                var entry = entries.nextElement();
                if (entry.isDirectory()) {
                    continue;
                }
                try (var input = jar.getInputStream(entry)) {
                    byte[] data = input.readAllBytes();
                    if (entry.getName().endsWith(".class")) {
                        ClassNode node = new ClassNode();
                        new ClassReader(data).accept(node, ClassReader.EXPAND_FRAMES);
                        pool.addClass(node);
                    } else {
                        pool.addResource(entry.getName(), data);
                    }
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return pool;
    }
}
