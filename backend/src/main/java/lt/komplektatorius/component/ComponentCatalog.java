package lt.komplektatorius.component;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import lt.komplektatorius.component.details.*;
import org.hibernate.query.criteria.JpaExpression;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

/** A fixed allowlist connects public filter parameters to typed entity properties. */
@Service
public class ComponentCatalog {
    private static final Set<String> COMMON_PARAMS = Set.of("q", "category", "manufacturer", "supplier",
            "minPrice", "maxPrice", "minPowerWatts", "maxPowerWatts", "page", "size", "sort");
    private final List<Definition> definitions;
    private final EntityManager entityManager;

    public ComponentCatalog(JsonMapper mapper, EntityManager entityManager) throws java.io.IOException {
        try (var input = getClass().getResourceAsStream("/catalog/definitions.json")) {
            definitions = List.of(mapper.readValue(input, Definition[].class));
        }
        this.entityManager = entityManager;
    }

    public record Field(String key, String path, String label, String kind, String unit, List<String> options) {
        public String minParameter() { return "min" + Character.toUpperCase(key.charAt(0)) + key.substring(1); }
        public String maxParameter() { return "max" + Character.toUpperCase(key.charAt(0)) + key.substring(1); }
    }
    public record Definition(ComponentCategory category, String title, String slug, List<Field> fields) {}
    public record Metadata(ComponentCategory category, String title, String slug, List<Field> fields, List<String> manufacturers) {}

    public Definition definition(ComponentCategory category) {
        return definitions.stream().filter(d -> d.category() == category).findFirst().orElseThrow();
    }

    public List<Definition> definitions() { return definitions; }

    @Transactional(readOnly = true)
    public Metadata metadata(ComponentCategory category) {
        Definition definition = definition(category);
        List<Field> fields = definition.fields().stream().map(field -> new Field(field.key(), field.path(),
                field.label(), field.kind(), field.unit(), field.kind().equals("text") ? options(category, field) : List.of())).toList();
        return new Metadata(category, definition.title(), definition.slug(), fields, options(category, null));
    }

    private List<String> options(ComponentCategory category, Field field) {
        var cb = entityManager.getCriteriaBuilder();
        var query = cb.createQuery(String.class);
        var root = query.from(Component.class);
        Expression<String> value = field == null ? root.get("manufacturer") : expression(root, cb, category, field).as(String.class);
        query.select(value).distinct(true).where(cb.equal(root.get("category"), category), cb.isNotNull(value));
        return entityManager.createQuery(query).getResultList().stream().filter(v -> !v.isBlank())
                .sorted(String.CASE_INSENSITIVE_ORDER).toList();
    }

    public Specification<Component> specification(ComponentCategory category, Map<String, String> parameters) {
        List<Field> fields = category == null ? List.of() : definition(category).fields();
        Set<String> allowed = new java.util.HashSet<>(COMMON_PARAMS);
        for (Field field : fields) {
            if (field.kind().equals("number")) { allowed.add(field.minParameter()); allowed.add(field.maxParameter()); }
            else allowed.add(field.key());
        }
        for (String key : parameters.keySet()) {
            if (!allowed.contains(key)) throw new IllegalArgumentException("Šiam komponento tipui netinka filtras: " + key);
        }
        // Validate before executing SQL (including queries that would otherwise return no rows).
        for (Field field : fields) {
            if (field.kind().equals("number")) {
                BigDecimal min = number(parameters.get(field.minParameter()));
                BigDecimal max = number(parameters.get(field.maxParameter()));
                if (min != null && max != null && min.compareTo(max) > 0) throw new IllegalArgumentException("Netinkamas intervalas.");
            } else if (field.kind().equals("boolean") && present(parameters.get(field.key()))
                    && !Set.of("true", "false").contains(parameters.get(field.key()))) {
                throw new IllegalArgumentException("Netinkama loginė reikšmė.");
            }
        }
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            for (Field field : fields) {
                if (field.kind().equals("number")) {
                    BigDecimal min = number(parameters.get(field.minParameter()));
                    BigDecimal max = number(parameters.get(field.maxParameter()));
                    if (min == null && max == null) continue;
                    Expression<BigDecimal> value = ((JpaExpression<?>) expression(root, cb, category, field)).cast(BigDecimal.class);
                    if (min != null) predicates.add(cb.ge(value, min));
                    if (max != null) predicates.add(cb.le(value, max));
                } else {
                    String filter = parameters.get(field.key());
                    if (!present(filter)) continue;
                    Expression<?> value = expression(root, cb, category, field);
                    predicates.add(field.kind().equals("boolean") ? cb.equal(value, Boolean.valueOf(filter))
                            : cb.equal(cb.lower(value.as(String.class)), filter.trim().toLowerCase(Locale.ROOT)));
                }
            }
            return cb.and(predicates.toArray(Predicate[]::new));
        };
    }

    private static boolean present(String value) { return value != null && !value.isBlank(); }
    private static BigDecimal number(String value) {
        if (!present(value)) return null;
        BigDecimal result = new BigDecimal(value);
        if (result.signum() < 0 || result.compareTo(new BigDecimal("1000000000")) > 0) throw new IllegalArgumentException("Netinkamas skaičius.");
        return result;
    }

    private static Expression<?> expression(Root<Component> root, CriteriaBuilder cb, ComponentCategory category, Field field) {
        var typed = cb.treat(root, entityType(category));
        String[] path = field.path().split("\\.");
        String attribute = switch (path[0]) {
            case "interface" -> "busInterface";
            default -> snakeToCamel(path[0]);
        };
        Expression<?> value = typed.get(attribute);
        if (path.length == 1) return value;
        List<Expression<?>> args = new ArrayList<>();
        args.add(value);
        Arrays.stream(path).skip(1).map(cb::literal).forEach(args::add);
        return cb.function("jsonb_extract_path_text", String.class, args.toArray(Expression[]::new));
    }

    private static String snakeToCamel(String value) {
        var matcher = java.util.regex.Pattern.compile("_([a-z0-9])").matcher(value);
        return matcher.replaceAll(result -> result.group(1).toUpperCase(Locale.ROOT));
    }

    public static Class<? extends Component> entityType(ComponentCategory category) {
        return switch (category) {
            case CPU -> CpuComponent.class;
            case GPU -> GpuComponent.class;
            case MOTHERBOARD -> MotherboardComponent.class;
            case RAM -> RamComponent.class;
            case STORAGE -> StorageComponent.class;
            case PSU -> PsuComponent.class;
            case CASE -> CaseComponent.class;
            case COOLER -> CoolerComponent.class;
        };
    }

    public static Component newComponent(ComponentCategory category) {
        return switch (category) {
            case CPU -> new CpuComponent();
            case GPU -> new GpuComponent();
            case MOTHERBOARD -> new MotherboardComponent();
            case RAM -> new RamComponent();
            case STORAGE -> new StorageComponent();
            case PSU -> new PsuComponent();
            case CASE -> new CaseComponent();
            case COOLER -> new CoolerComponent();
        };
    }
}
