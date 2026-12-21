package cute.bytebuffer.passes.impl.rename;

import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.core.TransformationContext;
import cute.bytebuffer.passes.Pass;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.SimpleRemapper;
import org.objectweb.asm.tree.ClassNode;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassRenamePass extends Pass {

    public ClassRenamePass() {
        super("classRename");
    }

    @Override
    public void apply(TransformationContext context) {
        ClassPool classPool = context.classPool();
        Map<String, String> mappings = new LinkedHashMap<>();
        int counter = 0;
        for (ClassNode node : classPool.classes()) {
            String name = node.name;
            if (context.exclusions().isClassExcluded(name)) {
                continue;
            }
            String target;
            do {
                target = "c" + Integer.toHexString(counter++);
            } while (classPool.findClass(target) != null);
            mappings.put(name, target);
        }

        SimpleRemapper remapper = new SimpleRemapper(Opcodes.ASM9, mappings) {
            @Override
            public String mapInnerClassName(
                    String name,
                    String outerName,
                    String innerName
            ) {
                if (innerName == null) {
                    return null;
                }

                return mappings.getOrDefault(name, innerName);
            }
        };

        Map<String, ClassNode> remapped = new LinkedHashMap<>();

        for (ClassNode classNode : classPool.classes()) {
            ClassNode copy = new ClassNode();
            classNode.accept(new ClassRemapper(copy, remapper));
            remapped.put(copy.name, copy);
        }

        classPool.replaceClasses(remapped.values());
        context.exclusions().remapMembers(remapper);
        context.hierarchy().invalidate();

        remapManifest(classPool, mappings);
        remapResources(classPool, mappings);
    }

    private void remapResources(ClassPool classPool, Map<String, String> mappings) {
        if (mappings.isEmpty()) {
            return;
        }

        List<String[]> tokens = new ArrayList<>();
        Map<String, String> dotted = new HashMap<>();
        for (Map.Entry<String, String> entry : mappings.entrySet()) {
            String oldInternal = entry.getKey();
            String newInternal = entry.getValue();
            String oldDotted = oldInternal.replace('/', '.');
            String newDotted = newInternal.replace('/', '.');
            tokens.add(new String[]{oldInternal, newInternal});
            tokens.add(new String[]{oldDotted, newDotted});
            dotted.put(oldDotted, newDotted);
        }
        tokens.sort((a, b) -> b[0].length() - a[0].length());

        Map<String, byte[]> remapped = new LinkedHashMap<>();
        for (Map.Entry<String, byte[]> entry : classPool.resources().entrySet()) {
            String key = entry.getKey();
            byte[] data = entry.getValue();

            if (isTextResource(key)) {
                String text = new String(data, StandardCharsets.UTF_8);
                for (String[] token : tokens) {
                    String regex = "(?<![\\w$./])" + Pattern.quote(token[0]) + "(?![\\w$./])";
                    text = text.replaceAll(regex, Matcher.quoteReplacement(token[1]));
                }
                data = text.getBytes(StandardCharsets.UTF_8);
            }

            if (key.startsWith("META-INF/services/")) {
                String iface = key.substring("META-INF/services/".length());
                String mapped = dotted.get(iface);
                if (mapped != null) {
                    key = "META-INF/services/" + mapped;
                }
            }

            remapped.put(key, data);
        }

        classPool.replaceResources(remapped);
    }

    private boolean isTextResource(String key) {
        if (key.startsWith("META-INF/services/")) {
            return true;
        }
        String lower = key.toLowerCase();
        return lower.endsWith(".json")
                || lower.endsWith(".txt")
                || lower.endsWith(".cfg")
                || lower.endsWith(".properties")
                || lower.endsWith(".accesswidener")
                || lower.endsWith(".aw");
    }

    private void remapManifest(ClassPool classPool, Map<String, String> mappings) {
        byte[] bytes = classPool.resources().get("META-INF/MANIFEST.MF");
        if (bytes == null) return;

        try {
            Manifest manifest = new Manifest(new ByteArrayInputStream(bytes));
            Attributes main = manifest.getMainAttributes();

            String mainClass = main.getValue(Attributes.Name.MAIN_CLASS);
            if (mainClass == null) return;

            String mapped = mappings.get(mainClass.replace('.', '/'));
            if (mapped == null) return;

            main.put(Attributes.Name.MAIN_CLASS, mapped.replace('/', '.'));

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            manifest.write(out);
            classPool.addResource("META-INF/MANIFEST.MF", out.toByteArray());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
