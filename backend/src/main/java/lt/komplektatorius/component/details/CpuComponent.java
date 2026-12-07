package lt.komplektatorius.component.details;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lt.komplektatorius.component.Component;
import lt.komplektatorius.component.ComponentCategory;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/** Specifications from BuildCores CPU; source revision is recorded with the bundled dataset. */
@Entity
@Table(name = "cpu_components")
public class CpuComponent extends Component {
    public CpuComponent() { setCategory(ComponentCategory.CPU); }

    @Column(name = "spec_weight")
    private Double weight;

    @Column(name = "spec_series", columnDefinition = "text")
    private String series;

    @Column(name = "spec_microarchitecture", columnDefinition = "text")
    private String microarchitecture;

    @Column(name = "spec_core_family", columnDefinition = "text")
    private String coreFamily;

    @Column(name = "spec_socket", columnDefinition = "text")
    private String socket;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_cores", columnDefinition = "jsonb")
    private Map<String, Object> cores;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_clocks", columnDefinition = "jsonb")
    private Map<String, Object> clocks;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_cache", columnDefinition = "jsonb")
    private Map<String, Object> cache;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_specifications", columnDefinition = "jsonb")
    private Map<String, Object> specifications;

    public Double getWeight() { return weight; }
    public void setWeight(Double value) { this.weight = value; }
    public String getSeries() { return series; }
    public void setSeries(String value) { this.series = value; }
    public String getMicroarchitecture() { return microarchitecture; }
    public void setMicroarchitecture(String value) { this.microarchitecture = value; }
    public String getCoreFamily() { return coreFamily; }
    public void setCoreFamily(String value) { this.coreFamily = value; }
    public String getSocket() { return socket; }
    public void setSocket(String value) { this.socket = value; }
    public Map<String, Object> getCores() { return cores; }
    public void setCores(Map<String, Object> value) { this.cores = value; }
    public Map<String, Object> getClocks() { return clocks; }
    public void setClocks(Map<String, Object> value) { this.clocks = value; }
    public Map<String, Object> getCache() { return cache; }
    public void setCache(Map<String, Object> value) { this.cache = value; }
    public Map<String, Object> getSpecifications() { return specifications; }
    public void setSpecifications(Map<String, Object> value) { this.specifications = value; }

    @Override
    public Map<String, Object> specificationValues() {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put("weight", weight);
        values.put("series", series);
        values.put("microarchitecture", microarchitecture);
        values.put("coreFamily", coreFamily);
        values.put("socket", socket);
        values.put("cores", cores);
        values.put("clocks", clocks);
        values.put("cache", cache);
        values.put("specifications", specifications);
        values.values().removeIf(java.util.Objects::isNull);
        return values;
    }

    @Override
    public void applySpecifications(Map<String, Object> values) {
        SpecificationValues.checkKeys(values, java.util.Set.of("weight", "series", "microarchitecture", "coreFamily", "socket", "cores", "clocks", "cache", "specifications"));
        if (values.containsKey("weight")) weight = SpecificationValues.number(values.get("weight"), "weight");
        if (values.containsKey("series")) series = SpecificationValues.text(values.get("series"), "series");
        if (values.containsKey("microarchitecture")) microarchitecture = SpecificationValues.text(values.get("microarchitecture"), "microarchitecture");
        if (values.containsKey("coreFamily")) coreFamily = SpecificationValues.text(values.get("coreFamily"), "coreFamily");
        if (values.containsKey("socket")) socket = SpecificationValues.text(values.get("socket"), "socket");
        if (values.containsKey("cores")) cores = SpecificationValues.object(values.get("cores"), "cores");
        if (values.containsKey("clocks")) clocks = SpecificationValues.object(values.get("clocks"), "clocks");
        if (values.containsKey("cache")) cache = SpecificationValues.object(values.get("cache"), "cache");
        if (values.containsKey("specifications")) specifications = SpecificationValues.object(values.get("specifications"), "specifications");
    }
}
