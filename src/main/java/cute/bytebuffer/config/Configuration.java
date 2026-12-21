package cute.bytebuffer.config;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public record Configuration(List<String> exclusions, Passes passes, @JsonSetter(nulls = Nulls.SET) Long seed) {
    public record Passes(Toggle stringObfuscation, Toggle numberXor, Toggle opaquePredicate,
                         DeadCode deadCode, DebugInfo debugInfoStrip, Toggle classRename, Toggle memberRename,
                         Toggle conditionObfuscation, Toggle controlFlowFlattening) {}

    public record Toggle(boolean enabled) {}

    public record DebugInfo(boolean enabled, boolean removeLineNumbers,
                            boolean removeLocalVariables, boolean removeSourceFile) {}

    public record DeadCode(boolean enabled, double insertChance) {
        public DeadCode {
            if (!(insertChance >= 0 && insertChance <= 1)) {
                throw new IllegalArgumentException("deadCode.insertChance must be between 0 and 1");
            }
        }
    }

    public static Configuration defaults() {
        var on = new Toggle(true);
        var passes = new Passes(on, on, on, new DeadCode(true, 0.3),
                new DebugInfo(true, true, true, true), on, on, on, new Toggle(false));
        return new Configuration(List.of(), passes, null);
    }

    private static final String IDENTIFIER = "\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*";
    private static final String OWNER = IDENTIFIER + "(?:[./]" + IDENTIFIER + ")*";
    private static final String TYPE = "\\[*+(?:[BCDFIJSZ]|L" + OWNER.replace("[./]", "/") + ";)";
    private static final String METHOD = "\\((?:" + TYPE + ")*\\)(?:V|" + TYPE + ")";
    private static final Pattern EXCLUSION = Pattern.compile(
            OWNER + "(?:#" + IDENTIFIER + "(?:" + METHOD + ")?)?");

    public Configuration {
        exclusions = List.copyOf(exclusions);
        for (String rule : exclusions) {
            if (!EXCLUSION.matcher(rule).matches()) {
                throw new IllegalArgumentException("Invalid exclusion '" + rule + "'");
            }
        }
    }

    public Configuration withExtraExclusions(String packages) {
        if (packages == null || packages.isBlank()) return this;
        var all = new ArrayList<>(exclusions);
        for (String pkg : packages.split(",")) {
            if (!pkg.isBlank()) all.add(pkg.trim().replaceFirst("[./]$", ""));
        }
        return new Configuration(all, passes, seed);
    }
}
