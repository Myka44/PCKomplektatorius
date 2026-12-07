package lt.komplektatorius.component.details;

import java.util.List;
import java.util.Map;
import java.util.Set;

/** Validation at the DTO/entity boundary; null means an unknown specification. */
public final class SpecificationValues {
    private SpecificationValues() {}

    public static void checkKeys(Map<String, Object> values, Set<String> allowed) {
        if (!allowed.containsAll(values.keySet())) throw new IllegalArgumentException("Nežinomas specifikacijos laukas.");
    }

    public static String text(Object value, String field) {
        if (value == null) return null;
        if (!(value instanceof String text) || text.length() > 2000) throw invalid(field);
        return text.trim().isEmpty() ? null : text.trim();
    }

    public static Double number(Object value, String field) {
        if (value == null) return null;
        if (!(value instanceof Number number) || !Double.isFinite(number.doubleValue()) || number.doubleValue() < 0) {
            throw invalid(field);
        }
        return number.doubleValue();
    }

    public static Boolean bool(Object value, String field) {
        if (value == null) return null;
        if (!(value instanceof Boolean bool)) throw invalid(field);
        return bool;
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> object(Object value, String field) {
        if (value == null) return null;
        if (!(value instanceof Map<?, ?> map) || map.size() > 100) throw invalid(field);
        return (Map<String, Object>) map;
    }

    @SuppressWarnings("unchecked")
    public static List<Object> array(Object value, String field) {
        if (value == null) return null;
        if (!(value instanceof List<?> list) || list.size() > 200) throw invalid(field);
        return (List<Object>) list;
    }

    private static IllegalArgumentException invalid(String field) {
        return new IllegalArgumentException("Netinkama specifikacijos reikšmė: " + field);
    }
}
