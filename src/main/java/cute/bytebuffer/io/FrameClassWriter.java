package cute.bytebuffer.io;

import cute.bytebuffer.core.ClassHierarchy;
import org.objectweb.asm.ClassWriter;

final class FrameClassWriter extends ClassWriter {

    private final ClassHierarchy hierarchy;

    FrameClassWriter(int flags, ClassHierarchy hierarchy) {
        super(flags);
        this.hierarchy = hierarchy;
    }

    @Override
    protected String getCommonSuperClass(String type1, String type2) {
        return hierarchy.commonSuperClass(type1, type2);
    }
}
