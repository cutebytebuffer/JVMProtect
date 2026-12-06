package cute.bytebuffer.core;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.*;
import java.util.jar.JarFile;

public class ClassPool {

    public final Map<String, ClassNode> classes = new LinkedHashMap<>();
    public final Map<String, byte[]> resources = new LinkedHashMap<>();
    private final List<String> exclusions = new ArrayList<>();

    public ClassPool(Path jarPath) {
        try (JarFile jar = new JarFile(jarPath.toFile())) {
            jar.stream()
                    .filter(entry -> !entry.isDirectory())
                    .forEach(entry -> {
                        try (var input = jar.getInputStream(entry)) {
                            if (entry.getName().endsWith(".class")) {
                                ClassNode node = new ClassNode();
                                new ClassReader(input.readAllBytes()).accept(node, 0);
                                classes.put(node.name, node);
                            } else {
                                resources.put(entry.getName(), input.readAllBytes());
                            }
                        } catch (IOException e) {
                            throw new UncheckedIOException(e);
                        }
                    });
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }


    public void addExclusion(String internalPackagePrefix) {
        exclusions.add(internalPackagePrefix);
    }

    public boolean isExcluded(String internalClassName) {
        for (String prefix : exclusions) {
            if (internalClassName.startsWith(prefix)) return true;
        }
        return false;
    }

    public Collection<ClassNode> includedClasses() {
        return classes.values().stream()
                .filter(c -> !isExcluded(c.name))
                .toList();
    }
}