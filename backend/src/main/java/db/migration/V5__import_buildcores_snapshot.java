package db.migration;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.PreparedStatement;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.zip.GZIPInputStream;
import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/** Imports the pinned offline snapshot once, within Flyway's migration transaction. */
public class V5__import_buildcores_snapshot extends BaseJavaMigration {
    private static final String RESOURCE = "/catalog/buildcores/";

    @Override
    public Integer getChecksum() { return 20261128; }

    @Override
    public void migrate(Context context) throws Exception {
        JsonMapper mapper = new JsonMapper();
        JsonNode manifest = mapper.readTree(getClass().getResourceAsStream(RESOURCE + "manifest.json"));
        Map<String, PreparedStatement> statements = new LinkedHashMap<>();
        try (PreparedStatement base = context.getConnection().prepareStatement("""
                INSERT INTO components(id, name, category, manufacturer, model, description, power_watts,
                    opendb_id, source_revision, source_url, metadata, identifiers, product_information, created_at, updated_at)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?::jsonb, ?::jsonb, ?::jsonb, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
                """);
             BufferedReader reader = new BufferedReader(new InputStreamReader(new GZIPInputStream(
                     getClass().getResourceAsStream(RESOURCE + "components.jsonl.gz")), StandardCharsets.UTF_8))) {
            for (var category : manifest.get("categories").properties()) {
                JsonNode definition = category.getValue();
                String columns = "id";
                String placeholders = "?";
                for (var field : definition.get("fields").properties()) {
                    columns += ", " + field.getValue().get("column").asString();
                    String type = field.getValue().get("type").asString();
                    placeholders += type.equals("object") || type.equals("array") ? ", ?::jsonb" : ", ?";
                }
                statements.put(category.getKey(), context.getConnection().prepareStatement("INSERT INTO "
                        + definition.get("table").asString() + "(" + columns + ") VALUES (" + placeholders + ")"));
            }
            int count = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                JsonNode record = mapper.readTree(line);
                JsonNode value = record.get("base");
                UUID id = UUID.fromString(value.get("id").asString());
                String category = value.get("category").asString();
                base.setObject(1, id);
                base.setString(2, value.get("name").asString());
                base.setString(3, category);
                base.setString(4, value.get("manufacturer").asString());
                base.setString(5, value.get("model").asString());
                base.setString(6, value.get("description").asString());
                base.setObject(7, value.get("power_watts").isNull() ? null : value.get("power_watts").asInt());
                base.setObject(8, id);
                base.setString(9, manifest.get("revision").asString());
                base.setString(10, value.get("source_url").asString());
                base.setString(11, value.get("metadata").toString());
                base.setString(12, value.get("identifiers").toString());
                base.setString(13, value.get("product_information").toString());
                base.addBatch();
                PreparedStatement details = statements.get(category);
                details.setObject(1, id);
                int index = 2;
                for (var field : manifest.get("categories").get(category).get("fields").properties()) {
                    JsonNode spec = record.get("specifications").get(field.getKey());
                    String type = field.getValue().get("type").asString();
                    if (spec == null || spec.isNull()) details.setObject(index, null);
                    else switch (type) {
                        case "number", "integer" -> details.setDouble(index, spec.asDouble());
                        case "boolean" -> details.setBoolean(index, spec.asBoolean());
                        case "object", "array" -> details.setString(index, spec.toString());
                        default -> details.setString(index, spec.asString());
                    }
                    index++;
                }
                details.addBatch();
                if (++count % 250 == 0) flush(base, statements);
            }
            flush(base, statements);
            if (count != manifest.get("totalComponents").asInt()) throw new IllegalStateException("Incomplete BuildCores snapshot");
        } finally {
            for (PreparedStatement statement : statements.values()) statement.close();
        }
    }

    private static void flush(PreparedStatement base, Map<String, PreparedStatement> details) throws Exception {
        base.executeBatch();
        for (PreparedStatement statement : details.values()) statement.executeBatch();
    }
}
