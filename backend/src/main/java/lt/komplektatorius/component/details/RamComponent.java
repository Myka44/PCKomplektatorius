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

/** Specifications from BuildCores RAM; source revision is recorded with the bundled dataset. */
@Entity
@Table(name = "ram_components")
public class RamComponent extends Component {
    public RamComponent() { setCategory(ComponentCategory.RAM); }

    @Column(name = "spec_weight")
    private Double weight;

    @Column(name = "spec_speed")
    private Double speed;

    @Column(name = "spec_ram_type", columnDefinition = "text")
    private String ramType;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_profile_support", columnDefinition = "jsonb")
    private List<Object> profileSupport;

    @Column(name = "spec_form_factor", columnDefinition = "text")
    private String formFactor;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_modules", columnDefinition = "jsonb")
    private Map<String, Object> modules;

    @Column(name = "spec_capacity")
    private Double capacity;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_color", columnDefinition = "jsonb")
    private List<Object> color;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_lighting", columnDefinition = "jsonb")
    private List<Object> lighting;

    @Column(name = "spec_cas_latency")
    private Double casLatency;

    @Column(name = "spec_timings", columnDefinition = "text")
    private String timings;

    @Column(name = "spec_voltage")
    private Double voltage;

    @Column(name = "spec_ecc", columnDefinition = "text")
    private String ecc;

    @Column(name = "spec_registered", columnDefinition = "text")
    private String registered;

    @Column(name = "spec_heat_spreader")
    private Boolean heatSpreader;

    @Column(name = "spec_rgb")
    private Boolean rgb;

    @Column(name = "spec_height")
    private Double height;

    public Double getWeight() { return weight; }
    public void setWeight(Double value) { this.weight = value; }
    public Double getSpeed() { return speed; }
    public void setSpeed(Double value) { this.speed = value; }
    public String getRamType() { return ramType; }
    public void setRamType(String value) { this.ramType = value; }
    public List<Object> getProfileSupport() { return profileSupport; }
    public void setProfileSupport(List<Object> value) { this.profileSupport = value; }
    public String getFormFactor() { return formFactor; }
    public void setFormFactor(String value) { this.formFactor = value; }
    public Map<String, Object> getModules() { return modules; }
    public void setModules(Map<String, Object> value) { this.modules = value; }
    public Double getCapacity() { return capacity; }
    public void setCapacity(Double value) { this.capacity = value; }
    public List<Object> getColor() { return color; }
    public void setColor(List<Object> value) { this.color = value; }
    public List<Object> getLighting() { return lighting; }
    public void setLighting(List<Object> value) { this.lighting = value; }
    public Double getCasLatency() { return casLatency; }
    public void setCasLatency(Double value) { this.casLatency = value; }
    public String getTimings() { return timings; }
    public void setTimings(String value) { this.timings = value; }
    public Double getVoltage() { return voltage; }
    public void setVoltage(Double value) { this.voltage = value; }
    public String getEcc() { return ecc; }
    public void setEcc(String value) { this.ecc = value; }
    public String getRegistered() { return registered; }
    public void setRegistered(String value) { this.registered = value; }
    public Boolean getHeatSpreader() { return heatSpreader; }
    public void setHeatSpreader(Boolean value) { this.heatSpreader = value; }
    public Boolean getRgb() { return rgb; }
    public void setRgb(Boolean value) { this.rgb = value; }
    public Double getHeight() { return height; }
    public void setHeight(Double value) { this.height = value; }

    @Override
    public Map<String, Object> specificationValues() {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put("weight", weight);
        values.put("speed", speed);
        values.put("ram_type", ramType);
        values.put("profile_support", profileSupport);
        values.put("form_factor", formFactor);
        values.put("modules", modules);
        values.put("capacity", capacity);
        values.put("color", color);
        values.put("lighting", lighting);
        values.put("cas_latency", casLatency);
        values.put("timings", timings);
        values.put("voltage", voltage);
        values.put("ecc", ecc);
        values.put("registered", registered);
        values.put("heat_spreader", heatSpreader);
        values.put("rgb", rgb);
        values.put("height", height);
        values.values().removeIf(java.util.Objects::isNull);
        return values;
    }

    @Override
    public void applySpecifications(Map<String, Object> values) {
        SpecificationValues.checkKeys(values, java.util.Set.of("weight", "speed", "ram_type", "profile_support", "form_factor", "modules", "capacity", "color", "lighting", "cas_latency", "timings", "voltage", "ecc", "registered", "heat_spreader", "rgb", "height"));
        if (values.containsKey("weight")) weight = SpecificationValues.number(values.get("weight"), "weight");
        if (values.containsKey("speed")) speed = SpecificationValues.number(values.get("speed"), "speed");
        if (values.containsKey("ram_type")) ramType = SpecificationValues.text(values.get("ram_type"), "ram_type");
        if (values.containsKey("profile_support")) profileSupport = SpecificationValues.array(values.get("profile_support"), "profile_support");
        if (values.containsKey("form_factor")) formFactor = SpecificationValues.text(values.get("form_factor"), "form_factor");
        if (values.containsKey("modules")) modules = SpecificationValues.object(values.get("modules"), "modules");
        if (values.containsKey("capacity")) capacity = SpecificationValues.number(values.get("capacity"), "capacity");
        if (values.containsKey("color")) color = SpecificationValues.array(values.get("color"), "color");
        if (values.containsKey("lighting")) lighting = SpecificationValues.array(values.get("lighting"), "lighting");
        if (values.containsKey("cas_latency")) casLatency = SpecificationValues.number(values.get("cas_latency"), "cas_latency");
        if (values.containsKey("timings")) timings = SpecificationValues.text(values.get("timings"), "timings");
        if (values.containsKey("voltage")) voltage = SpecificationValues.number(values.get("voltage"), "voltage");
        if (values.containsKey("ecc")) ecc = SpecificationValues.text(values.get("ecc"), "ecc");
        if (values.containsKey("registered")) registered = SpecificationValues.text(values.get("registered"), "registered");
        if (values.containsKey("heat_spreader")) heatSpreader = SpecificationValues.bool(values.get("heat_spreader"), "heat_spreader");
        if (values.containsKey("rgb")) rgb = SpecificationValues.bool(values.get("rgb"), "rgb");
        if (values.containsKey("height")) height = SpecificationValues.number(values.get("height"), "height");
    }
}
