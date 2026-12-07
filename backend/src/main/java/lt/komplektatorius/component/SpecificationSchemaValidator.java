package lt.komplektatorius.component;

import java.util.EnumMap;
import java.util.Map;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/** Checks user-supplied specifications against the pinned source schema, including nested objects. */
@Component
public class SpecificationSchemaValidator {
    private final Map<ComponentCategory, JsonNode> schemas = new EnumMap<>(ComponentCategory.class);
    private final JsonMapper mapper;

    public SpecificationSchemaValidator(JsonMapper mapper) throws java.io.IOException {
        this.mapper = mapper;
        for (ComponentCategory category : ComponentCategory.values()) {
            String name = switch (category) {
                case MOTHERBOARD -> "Motherboard";
                case STORAGE -> "Storage";
                case CASE -> "PCCase";
                case COOLER -> "CPUCooler";
                default -> category.name();
            };
            try (var input = getClass().getResourceAsStream("/catalog/buildcores/schemas/" + name + ".schema.json")) {
                schemas.put(category, mapper.readTree(input).get("properties"));
            }
        }
    }

    public void validate(ComponentCategory category, Map<String, Object> specifications) {
        if (specifications == null) return;
        JsonNode values = mapper.valueToTree(specifications);
        for (var field : values.properties()) {
            JsonNode schema = schemas.get(category).get(field.getKey());
            if (schema == null) throw invalid(field.getKey());
            validateValue(field.getValue(), schema, field.getKey(), 0);
        }
    }

    private void validateValue(JsonNode value, JsonNode schema, String path, int depth) {
        if (depth > 12) throw invalid(path);
        // A cleared optional field is represented as null.
        if (value.isNull()) return;
        JsonNode types = schema.get("type");
        if (types != null) {
            boolean valid = types.isArray() ? types.valueStream().anyMatch(type -> matches(value, type.asString()))
                    : matches(value, types.asString());
            if (!valid) throw invalid(path);
        }
        if (schema.has("enum") && schema.get("enum").valueStream().noneMatch(value::equals)) throw invalid(path);
        if (value.isNumber() && (!Double.isFinite(value.asDouble()) || value.asDouble() < 0)) throw invalid(path);
        if (value.isString() && value.asString().length() > 2000) throw invalid(path);
        if (value.isObject()) {
            if (value.size() > 100) throw invalid(path);
            JsonNode properties = schema.get("properties");
            if (properties != null) for (var child : value.properties()) {
                if (!properties.has(child.getKey())) throw invalid(path + "." + child.getKey());
                validateValue(child.getValue(), properties.get(child.getKey()), path + "." + child.getKey(), depth + 1);
            }
        }
        if (value.isArray()) {
            if (value.size() > 200) throw invalid(path);
            JsonNode items = schema.get("items");
            if (items != null) for (JsonNode item : value) validateValue(item, items, path, depth + 1);
        }
    }

    private boolean matches(JsonNode value, String type) {
        return switch (type) {
            case "string" -> value.isString();
            case "number" -> value.isNumber();
            case "integer" -> value.isIntegralNumber();
            case "boolean" -> value.isBoolean();
            case "object" -> value.isObject();
            case "array" -> value.isArray();
            case "null" -> value.isNull();
            default -> false;
        };
    }

    private IllegalArgumentException invalid(String path) {
        return new IllegalArgumentException("Netinkama specifikacija: " + path);
    }
}
