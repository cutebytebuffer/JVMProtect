package cute.bytebuffer.passes.impl.rename;

import java.util.Map;

record MemberMappings(
        Map<String, Map<String, String>> declaredFields,
        Map<String, Map<String, String>> resolvedFields,
        Map<String, Map<String, String>> resolvedMethods
) {}
