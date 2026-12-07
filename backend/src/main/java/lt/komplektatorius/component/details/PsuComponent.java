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

/** Specifications from BuildCores PSU; source revision is recorded with the bundled dataset. */
@Entity
@Table(name = "psu_components")
public class PsuComponent extends Component {
    public PsuComponent() { setCategory(ComponentCategory.PSU); }

    @Column(name = "spec_weight")
    private Double weight;

    @Column(name = "spec_wattage")
    private Double wattage;

    @Column(name = "spec_form_factor", columnDefinition = "text")
    private String formFactor;

    @Column(name = "spec_efficiency_rating", columnDefinition = "text")
    private String efficiencyRating;

    @Column(name = "spec_cybernetics_efficiency_rating", columnDefinition = "text")
    private String cyberneticsEfficiencyRating;

    @Column(name = "spec_cybernetics_noise_rating", columnDefinition = "text")
    private String cyberneticsNoiseRating;

    @Column(name = "spec_modular", columnDefinition = "text")
    private String modular;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_color", columnDefinition = "jsonb")
    private List<Object> color;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_lighting", columnDefinition = "jsonb")
    private List<Object> lighting;

    @Column(name = "spec_length")
    private Double length;

    @Column(name = "spec_fanless")
    private Boolean fanless;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_connectors", columnDefinition = "jsonb")
    private Map<String, Object> connectors;

    public Double getWeight() { return weight; }
    public void setWeight(Double value) { this.weight = value; }
    public Double getWattage() { return wattage; }
    public void setWattage(Double value) { this.wattage = value; }
    public String getFormFactor() { return formFactor; }
    public void setFormFactor(String value) { this.formFactor = value; }
    public String getEfficiencyRating() { return efficiencyRating; }
    public void setEfficiencyRating(String value) { this.efficiencyRating = value; }
    public String getCyberneticsEfficiencyRating() { return cyberneticsEfficiencyRating; }
    public void setCyberneticsEfficiencyRating(String value) { this.cyberneticsEfficiencyRating = value; }
    public String getCyberneticsNoiseRating() { return cyberneticsNoiseRating; }
    public void setCyberneticsNoiseRating(String value) { this.cyberneticsNoiseRating = value; }
    public String getModular() { return modular; }
    public void setModular(String value) { this.modular = value; }
    public List<Object> getColor() { return color; }
    public void setColor(List<Object> value) { this.color = value; }
    public List<Object> getLighting() { return lighting; }
    public void setLighting(List<Object> value) { this.lighting = value; }
    public Double getLength() { return length; }
    public void setLength(Double value) { this.length = value; }
    public Boolean getFanless() { return fanless; }
    public void setFanless(Boolean value) { this.fanless = value; }
    public Map<String, Object> getConnectors() { return connectors; }
    public void setConnectors(Map<String, Object> value) { this.connectors = value; }

    @Override
    public Map<String, Object> specificationValues() {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put("weight", weight);
        values.put("wattage", wattage);
        values.put("form_factor", formFactor);
        values.put("efficiency_rating", efficiencyRating);
        values.put("cybernetics_efficiency_rating", cyberneticsEfficiencyRating);
        values.put("cybernetics_noise_rating", cyberneticsNoiseRating);
        values.put("modular", modular);
        values.put("color", color);
        values.put("lighting", lighting);
        values.put("length", length);
        values.put("fanless", fanless);
        values.put("connectors", connectors);
        values.values().removeIf(java.util.Objects::isNull);
        return values;
    }

    @Override
    public void applySpecifications(Map<String, Object> values) {
        SpecificationValues.checkKeys(values, java.util.Set.of("weight", "wattage", "form_factor", "efficiency_rating", "cybernetics_efficiency_rating", "cybernetics_noise_rating", "modular", "color", "lighting", "length", "fanless", "connectors"));
        if (values.containsKey("weight")) weight = SpecificationValues.number(values.get("weight"), "weight");
        if (values.containsKey("wattage")) wattage = SpecificationValues.number(values.get("wattage"), "wattage");
        if (values.containsKey("form_factor")) formFactor = SpecificationValues.text(values.get("form_factor"), "form_factor");
        if (values.containsKey("efficiency_rating")) efficiencyRating = SpecificationValues.text(values.get("efficiency_rating"), "efficiency_rating");
        if (values.containsKey("cybernetics_efficiency_rating")) cyberneticsEfficiencyRating = SpecificationValues.text(values.get("cybernetics_efficiency_rating"), "cybernetics_efficiency_rating");
        if (values.containsKey("cybernetics_noise_rating")) cyberneticsNoiseRating = SpecificationValues.text(values.get("cybernetics_noise_rating"), "cybernetics_noise_rating");
        if (values.containsKey("modular")) modular = SpecificationValues.text(values.get("modular"), "modular");
        if (values.containsKey("color")) color = SpecificationValues.array(values.get("color"), "color");
        if (values.containsKey("lighting")) lighting = SpecificationValues.array(values.get("lighting"), "lighting");
        if (values.containsKey("length")) length = SpecificationValues.number(values.get("length"), "length");
        if (values.containsKey("fanless")) fanless = SpecificationValues.bool(values.get("fanless"), "fanless");
        if (values.containsKey("connectors")) connectors = SpecificationValues.object(values.get("connectors"), "connectors");
    }
}
