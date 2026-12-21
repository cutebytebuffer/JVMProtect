package cute.bytebuffer.passes.impl.rename;

import cute.bytebuffer.core.ClassHierarchy;
import cute.bytebuffer.core.ClassPool;
import cute.bytebuffer.core.TransformationContext;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static cute.bytebuffer.util.AccessUtil.isEnum;
import static cute.bytebuffer.util.AccessUtil.isEnumConstant;
import static cute.bytebuffer.util.AccessUtil.isPrivate;
import static cute.bytebuffer.util.AccessUtil.isVirtual;
import static cute.bytebuffer.util.ClassNodeUtil.findMethod;
import static cute.bytebuffer.util.ClassNodeUtil.supertypes;
import static cute.bytebuffer.util.MethodNodeUtil.isCandidate;
import static cute.bytebuffer.util.MethodNodeUtil.methodKey;

final class MemberMappingAnalysis {

    private static final Set<String> EXCLUDED_METHOD_NAMES = Set.of("<init>", "<clinit>", "main");
    private int counter = 0;
    private final Map<String, Map<String, String>> fieldMappings = new HashMap<>();
    private final Map<String, Map<String, String>> resolvedFields = new HashMap<>();
    private final Map<String, Map<String, String>> resolvedMethods = new HashMap<>();

    private final ClassHierarchy hierarchy;

    private final UnionFind groups = new UnionFind();
    private final Set<String> blockedIds = new HashSet<>();
    private final Set<String> blockedRoots = new HashSet<>();
    private final Map<String, String> groupName = new HashMap<>();

    private final TransformationContext context;
    private final Set<String> reserved = new HashSet<>();
    private final ClassPool classPool;

    MemberMappingAnalysis(TransformationContext context) {
        this.context = context;
        this.classPool = context.classPool();
        this.hierarchy = context.hierarchy();
        for (ClassNode node : classPool.classes()) {
            node.fields.forEach(field -> reserved.add(field.name));
            node.methods.forEach(method -> reserved.add(method.name));
        }
    }

    MemberMappings analyze() {
        collectFieldMappings();
        buildResolvedFields();
        analyzeMethods();
        resolveBlockedRoots();
        buildResolvedMethods();
        return new MemberMappings(fieldMappings, resolvedFields, resolvedMethods);
    }

    private void collectFieldMappings() {
        for (ClassNode classNode : context.includedClasses()) {
            Map<String, String> fields = fieldMappings.computeIfAbsent(classNode.name, k -> new HashMap<>());
            for (FieldNode fieldNode : classNode.fields) {
                if (isEnumConstant(fieldNode) || context.exclusions().isFieldExcluded(classNode, fieldNode)) {
                    continue;
                }
                fields.put(fieldNode.name, nextName());
            }
        }
    }

    private void buildResolvedFields() {
        for (ClassNode classNode : classPool.classes()) {
            Map<String, String> visible = new HashMap<>();
            for (String superName : hierarchy.allSupers(classNode)) {
                if (context.exclusions().isClassExcluded(superName)) {
                    continue;
                }
                Map<String, String> inherited = fieldMappings.get(superName);
                if (inherited != null) {
                    visible.putAll(inherited);
                }
            }
            for (FieldNode field : classNode.fields) {
                visible.remove(field.name);
            }
            Map<String, String> own = fieldMappings.get(classNode.name);
            if (own != null) {
                visible.putAll(own);
            }
            resolvedFields.put(classNode.name, visible);
        }
    }

    private void analyzeMethods() {
        for (ClassNode classNode : classPool.classes()) {
            for (MethodNode methodNode : classNode.methods) {
                if (!isCandidate(methodNode)) {
                    continue;
                }
                String sig = methodKey(methodNode.name, methodNode.desc);
                String id = id(classNode.name, sig);
                groups.find(id);

                if (isBlocked(classNode, methodNode)) {
                    blockedIds.add(id);
                }

                if (!isVirtual(methodNode)) {
                    continue;
                }

                for (String superName : hierarchy.allSupers(classNode)) {
                    if (context.exclusions().isClassExcluded(superName)) {
                        continue;
                    }
                    ClassNode superNode = classPool.findClass(superName);
                    if (superNode != null && declaresVirtual(superNode, methodNode.name, methodNode.desc)) {
                        groups.union(id, id(superName, sig));
                    }
                }
            }
        }
    }

    private void resolveBlockedRoots() {
        for (String id : blockedIds) {
            blockedRoots.add(groups.find(id));
        }
    }

    private void buildResolvedMethods() {
        for (ClassNode classNode : classPool.classes()) {
            Map<String, String> visible = new HashMap<>();

            for (String superName : hierarchy.allSupers(classNode)) {
                if (context.exclusions().isClassExcluded(superName)) {
                    continue;
                }
                ClassNode superNode = classPool.findClass(superName);
                if (superNode == null) {
                    continue;
                }
                for (MethodNode methodNode : superNode.methods) {
                    if (!isCandidate(methodNode) || isPrivate(methodNode)) {
                        continue;
                    }
                    putName(visible, superName, methodNode);
                }
            }

            for (MethodNode methodNode : classNode.methods) {
                if (isCandidate(methodNode)) {
                    putName(visible, classNode.name, methodNode);
                }
            }

            resolvedMethods.put(classNode.name, visible);
        }
    }

    private void putName(Map<String, String> target, String owner, MethodNode methodNode) {
        String sig = methodKey(methodNode.name, methodNode.desc);
        String root = groups.find(id(owner, sig));
        if (blockedRoots.contains(root)) {
            target.remove(sig);
            return;
        }
        target.put(sig, groupName.computeIfAbsent(root, k -> nextName()));
    }

    private boolean isBlocked(ClassNode classNode, MethodNode methodNode) {
        if (context.exclusions().isMethodExcluded(classNode, methodNode)
                || EXCLUDED_METHOD_NAMES.contains(methodNode.name)) {
            return true;
        }
        if ((methodNode.access & Opcodes.ACC_NATIVE) != 0) {
            return true;
        }
        if (isEnum(classNode) && (methodNode.name.equals("values") || methodNode.name.equals("valueOf"))) {
            return true;
        }
        if (!isVirtual(methodNode)) {
            return false;
        }
        return isNameLocked(classNode, methodNode.name, methodNode.desc, new HashSet<>());
    }

    private boolean isNameLocked(ClassNode node, String name, String desc, Set<String> seen) {
        for (String superName : supertypes(node)) {
            if (!seen.add(superName)) {
                continue;
            }
            ClassNode superNode = classPool.findClass(superName);
            if (superNode == null) {
                if (hierarchy.maybeLibraryMethod(superName, name + desc)) {
                    return true;
                }
            } else if (context.exclusions().isClassExcluded(superName)) {
                if (findMethod(superNode, name, desc) != null) {
                    return true;
                }
                if (isNameLocked(superNode, name, desc, seen)) {
                    return true;
                }
            } else if (isNameLocked(superNode, name, desc, seen)) {
                return true;
            }
        }
        return false;
    }

    private boolean declaresVirtual(ClassNode classNode, String name, String desc) {
        MethodNode methodNode = findMethod(classNode, name, desc);
        return methodNode != null && isVirtual(methodNode);
    }

    private String id(String owner, String sig) {
        return owner + " " + sig;
    }

    private String nextName() {
        String name;
        do {
            name = "a" + Integer.toHexString(counter++);
        } while (reserved.contains(name));
        return name;
    }

    private static final class UnionFind {
        private final Map<String, String> parent = new HashMap<>();

        String find(String x) {
            String root = parent.computeIfAbsent(x, k -> x);
            if (!root.equals(x)) {
                root = find(root);
                parent.put(x, root);
            }
            return root;
        }

        void union(String a, String b) {
            String ra = find(a);
            String rb = find(b);
            if (!ra.equals(rb)) {
                parent.put(ra, rb);
            }
        }
    }
}
