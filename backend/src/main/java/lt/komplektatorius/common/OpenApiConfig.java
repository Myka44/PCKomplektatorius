package lt.komplektatorius.common;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.IntegerSchema;
import io.swagger.v3.oas.models.media.ObjectSchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import lt.komplektatorius.component.ComponentCatalog;
import io.swagger.v3.oas.models.parameters.Parameter;
import org.springdoc.core.customizers.OpenApiCustomizer;

@Configuration
public class OpenApiConfig {
    @Bean
    OpenApiCustomizer componentSpecificationFilters(ComponentCatalog catalog) {
        return api -> {
            var operation = api.getPaths().get("/api/v1/components").getGet();
            Map<String, Parameter> parameters = new java.util.LinkedHashMap<>();
            for (var definition : catalog.definitions()) for (var field : definition.fields()) {
                var names = field.kind().equals("number") ? java.util.List.of(field.minParameter(), field.maxParameter())
                        : java.util.List.of(field.key());
                for (String name : names) {
                    Parameter parameter = parameters.computeIfAbsent(name, key -> new Parameter().name(key).in("query")
                            .required(false).description(field.label() + (field.unit().isBlank() ? "" : " (" + field.unit() + ")")
                                    + ". Kategorijos: ")
                            .schema(field.kind().equals("number") ? new io.swagger.v3.oas.models.media.NumberSchema().minimum(java.math.BigDecimal.ZERO)
                                    : field.kind().equals("boolean") ? new io.swagger.v3.oas.models.media.BooleanSchema() : new StringSchema()));
                    parameter.setDescription(parameter.getDescription() + definition.category().name() + " ");
                }
            }
            parameters.values().forEach(operation::addParametersItem);
            operation.setDescription("Specifikacijų filtrai veikia tik su atitinkamu category. Filtravimas atliekamas prieš puslapiavimą. "
                    + "Galimos filtrų reikšmės: GET /api/v1/components/categories/{category}/filters. Nežinomi ir netinkamo tipo filtrai grąžina 400.");
        };
    }

    @Bean
    OpenAPI openApi() {
        return new OpenAPI()
                .info(new Info().title("PC Komplektatorius API").version("1.0.0")
                        .description("Kompiuterių komplektacijų, komponentų ir mockintų pasiūlymų REST API."))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT"))
                        .addSchemas("ProblemDetail", new ObjectSchema()
                                .addProperty("type", new StringSchema().format("uri")
                                        .example("https://pc-builder.example/problems/400"))
                                .addProperty("title", new StringSchema().example("Netinkami duomenys"))
                                .addProperty("status", new IntegerSchema().example(400))
                                .addProperty("detail", new StringSchema().example("Patikrinkite pažymėtus laukus."))
                                .addProperty("instance", new StringSchema().format("uri").example("/api/v1/components"))
                                .addProperty("errors", new ObjectSchema()
                                        .description("Laukų validacijos klaidos")
                                        .example(Map.of("name", "Pavadinimą turi sudaryti 3–100 simbolių")))));
    }

    @Bean
    OperationCustomizer standardProblemResponses() {
        return (operation, handlerMethod) -> {
            addProblem(operation.getResponses(), "400", "Netinkama užklausa arba validacijos klaida");
            addProblem(operation.getResponses(), "401", "Nėra galiojančio access tokeno");
            addProblem(operation.getResponses(), "403", "Rolė arba savininkas nesuteikia teisės");
            addProblem(operation.getResponses(), "404", "Objektas arba hierarchinis ryšys nerastas");
            addProblem(operation.getResponses(), "409", "Duomenų arba būsenos konfliktas");
            return operation;
        };
    }

    private void addProblem(io.swagger.v3.oas.models.responses.ApiResponses responses,
                            String status, String description) {
        if (!responses.containsKey(status)) {
            responses.addApiResponse(status, new ApiResponse().description(description)
                    .content(new Content().addMediaType("application/problem+json",
                            new io.swagger.v3.oas.models.media.MediaType()
                                    .schema(new Schema<>().$ref("#/components/schemas/ProblemDetail")))));
        }
    }
}
