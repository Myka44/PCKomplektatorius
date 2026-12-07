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

/** Specifications from BuildCores Storage; source revision is recorded with the bundled dataset. */
@Entity
@Table(name = "storage_components")
public class StorageComponent extends Component {
    public StorageComponent() { setCategory(ComponentCategory.STORAGE); }

    @Column(name = "spec_weight")
    private Double weight;

    @Column(name = "spec_capacity")
    private Double capacity;

    @Column(name = "spec_storage_type", columnDefinition = "text")
    private String storageType;

    @Column(name = "spec_form_factor", columnDefinition = "text")
    private String formFactor;

    @Column(name = "spec_interface", columnDefinition = "text")
    private String busInterface;

    @Column(name = "spec_cache")
    private Double cache;

    @Column(name = "spec_nvme")
    private Boolean nvme;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_lighting", columnDefinition = "jsonb")
    private List<Object> lighting;

    public Double getWeight() { return weight; }
    public void setWeight(Double value) { this.weight = value; }
    public Double getCapacity() { return capacity; }
    public void setCapacity(Double value) { this.capacity = value; }
    public String getStorageType() { return storageType; }
    public void setStorageType(String value) { this.storageType = value; }
    public String getFormFactor() { return formFactor; }
    public void setFormFactor(String value) { this.formFactor = value; }
    public String getBusInterface() { return busInterface; }
    public void setBusInterface(String value) { this.busInterface = value; }
    public Double getCache() { return cache; }
    public void setCache(Double value) { this.cache = value; }
    public Boolean getNvme() { return nvme; }
    public void setNvme(Boolean value) { this.nvme = value; }
    public List<Object> getLighting() { return lighting; }
    public void setLighting(List<Object> value) { this.lighting = value; }

    @Override
    public Map<String, Object> specificationValues() {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put("weight", weight);
        values.put("capacity", capacity);
        values.put("storage_type", storageType);
        values.put("form_factor", formFactor);
        values.put("interface", busInterface);
        values.put("cache", cache);
        values.put("nvme", nvme);
        values.put("lighting", lighting);
        values.values().removeIf(java.util.Objects::isNull);
        return values;
    }

    @Override
    public void applySpecifications(Map<String, Object> values) {
        SpecificationValues.checkKeys(values, java.util.Set.of("weight", "capacity", "storage_type", "form_factor", "interface", "cache", "nvme", "lighting"));
        if (values.containsKey("weight")) weight = SpecificationValues.number(values.get("weight"), "weight");
        if (values.containsKey("capacity")) capacity = SpecificationValues.number(values.get("capacity"), "capacity");
        if (values.containsKey("storage_type")) storageType = SpecificationValues.text(values.get("storage_type"), "storage_type");
        if (values.containsKey("form_factor")) formFactor = SpecificationValues.text(values.get("form_factor"), "form_factor");
        if (values.containsKey("interface")) busInterface = SpecificationValues.text(values.get("interface"), "interface");
        if (values.containsKey("cache")) cache = SpecificationValues.number(values.get("cache"), "cache");
        if (values.containsKey("nvme")) nvme = SpecificationValues.bool(values.get("nvme"), "nvme");
        if (values.containsKey("lighting")) lighting = SpecificationValues.array(values.get("lighting"), "lighting");
    }
}
