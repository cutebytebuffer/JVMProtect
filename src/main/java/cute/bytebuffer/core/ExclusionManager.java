package cute.bytebuffer.core;

import cute.bytebuffer.annotation.Keep;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class ExclusionManager {
    private static final String KEEP = Type.getDescriptor(Keep.class);
    private final Set<String> classes = new HashSet<>();
    private final Set<String> fields = new HashSet<>();
    private final Set<String> methods = new HashSet<>();

    public ExclusionManager(ClassPool pool, List<String> rules) {
        Set<String> names = new HashSet<>();
        Set<String> members = new HashSet<>();
        for (String rule : rules) {
            String normalized = rule.replace('.', '/');
            if (rule.contains("#")) members.add(normalized);
            else names.add(normalized);
        }
        for (ClassNode node : pool.classes()) {
            if (node.name.equals(Type.getInternalName(Keep.class))
                    || annotated(node.visibleAnnotations, node.invisibleAnnotations)
                    || names.stream().anyMatch(n -> node.name.equals(n) || node.name.startsWith(n + "/"))) {
                classes.add(node.name);
                continue;
            }
            for (FieldNode field : node.fields) {
                String key = node.name + "#" + field.name;
                if (members.contains(key) || annotated(field.visibleAnnotations, field.invisibleAnnotations)) {
                    fields.add(key);
                }
            }
            for (MethodNode method : node.methods) {
                String key = node.name + "#" + method.name + method.desc;
                if (members.contains(key) || annotated(method.visibleAnnotations, method.invisibleAnnotations)) {
                    methods.add(key);
                }
            }
        }
    }

    private boolean annotated(List<AnnotationNode> visible, List<AnnotationNode> invisible) {
        return (visible != null && visible.stream().anyMatch(a -> KEEP.equals(a.desc)))
                || (invisible != null && invisible.stream().anyMatch(a -> KEEP.equals(a.desc)));
    }

    public boolean isClassExcluded(String owner) {
        return classes.contains(owner);
    }

    public boolean isFieldExcluded(ClassNode owner, FieldNode field) {
        return isClassExcluded(owner.name) || fields.contains(owner.name + "#" + field.name);
    }

    public boolean isMethodExcluded(ClassNode owner, MethodNode method) {
        return isClassExcluded(owner.name) || methods.contains(owner.name + "#" + method.name + method.desc);
    }

    public void remapMembers(Remapper remapper) {
        remap(fields, remapper);
        remap(methods, remapper);
    }

    private void remap(Set<String> keys, Remapper remapper) {
        var mapped = new HashSet<String>();
        for (String key : keys) {
            int hash = key.indexOf('#');
            int desc = key.indexOf('(', hash);
            String owner = remapper.mapType(key.substring(0, hash));
            mapped.add(desc < 0 ? owner + key.substring(hash)
                    : owner + key.substring(hash, desc) + remapper.mapMethodDesc(key.substring(desc)));
        }
        keys.clear();
        keys.addAll(mapped);
    }
}
