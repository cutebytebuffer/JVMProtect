package cute.bytebuffer.core;

import org.objectweb.asm.tree.ClassNode;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ClassPool {

    private final Map<String, ClassNode> classes = new LinkedHashMap<>();
    private final Map<String, byte[]> resources = new LinkedHashMap<>();

    public Collection<ClassNode> classes() {
        return Collections.unmodifiableCollection(classes.values());
    }

    public ClassNode findClass(String name) {
        return classes.get(name);
    }

    public void addClass(ClassNode node) {
        classes.put(node.name, node);
    }

    public void replaceClasses(Collection<ClassNode> nodes) {
        var snapshot = List.copyOf(nodes);
        classes.clear();
        snapshot.forEach(this::addClass);
    }

    public Map<String, byte[]> resources() {
        return Collections.unmodifiableMap(resources);
    }

    public void addResource(String name, byte[] data) {
        resources.put(name, data);
    }

    public void replaceResources(Map<String, byte[]> updated) {
        var snapshot = new LinkedHashMap<>(updated);
        resources.clear();
        resources.putAll(snapshot);
    }
}
