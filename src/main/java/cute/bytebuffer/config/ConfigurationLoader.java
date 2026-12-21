package cute.bytebuffer.config;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.StreamReadFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class ConfigurationLoader {
    private static final JsonMapper JSON = JsonMapper.builder()
            .enable(StreamReadFeature.STRICT_DUPLICATE_DETECTION)
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)
            .disable(DeserializationFeature.ACCEPT_FLOAT_AS_INT)
            .disable(MapperFeature.ALLOW_COERCION_OF_SCALARS)
            .defaultSetterInfo(JsonSetter.Value.construct(Nulls.FAIL, Nulls.FAIL))
            .build();

    public Configuration load(Path path) throws IOException {
        try {
            JsonNode input = JSON.readTree(Files.readString(path));
            if (!input.isObject()) throw new IllegalArgumentException("Expected a JSON object in " + path);
            for (JsonNode rule : input.path("exclusions")) {
                if (!rule.isTextual()) throw new IllegalArgumentException("Exclusions must be strings");
            }

            ObjectNode defaults = JSON.valueToTree(Configuration.defaults());
            return JSON.treeToValue(JSON.updateValue(defaults, input), Configuration.class);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException(path + " - " + e.getOriginalMessage(), e);
        }
    }

    public void save(Configuration config, Path path) throws IOException {
        String json = JSON.writerWithDefaultPrettyPrinter().writeValueAsString(config);
        Files.writeString(path, json + System.lineSeparator(), StandardOpenOption.CREATE_NEW);
    }
}
