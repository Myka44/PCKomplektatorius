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

/** Specifications from BuildCores CPUCooler; source revision is recorded with the bundled dataset. */
@Entity
@Table(name = "cooler_components")
public class CoolerComponent extends Component {
    public CoolerComponent() { setCategory(ComponentCategory.COOLER); }

    @Column(name = "spec_weight")
    private Double weight;

    @Column(name = "spec_min_fan_rpm")
    private Double minFanRpm;

    @Column(name = "spec_max_fan_rpm")
    private Double maxFanRpm;

    @Column(name = "spec_min_noise_level")
    private Double minNoiseLevel;

    @Column(name = "spec_max_noise_level")
    private Double maxNoiseLevel;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_color", columnDefinition = "jsonb")
    private List<Object> color;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_lighting", columnDefinition = "jsonb")
    private List<Object> lighting;

    @Column(name = "spec_height")
    private Double height;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_cpu_sockets", columnDefinition = "jsonb")
    private List<Object> cpuSockets;

    @Column(name = "spec_water_cooled")
    private Boolean waterCooled;

    @Column(name = "spec_radiator_size")
    private Double radiatorSize;

    @Column(name = "spec_fanless")
    private Boolean fanless;

    @Column(name = "spec_fan_size")
    private Double fanSize;

    @Column(name = "spec_fan_quantity")
    private Double fanQuantity;

    public Double getWeight() { return weight; }
    public void setWeight(Double value) { this.weight = value; }
    public Double getMinFanRpm() { return minFanRpm; }
    public void setMinFanRpm(Double value) { this.minFanRpm = value; }
    public Double getMaxFanRpm() { return maxFanRpm; }
    public void setMaxFanRpm(Double value) { this.maxFanRpm = value; }
    public Double getMinNoiseLevel() { return minNoiseLevel; }
    public void setMinNoiseLevel(Double value) { this.minNoiseLevel = value; }
    public Double getMaxNoiseLevel() { return maxNoiseLevel; }
    public void setMaxNoiseLevel(Double value) { this.maxNoiseLevel = value; }
    public List<Object> getColor() { return color; }
    public void setColor(List<Object> value) { this.color = value; }
    public List<Object> getLighting() { return lighting; }
    public void setLighting(List<Object> value) { this.lighting = value; }
    public Double getHeight() { return height; }
    public void setHeight(Double value) { this.height = value; }
    public List<Object> getCpuSockets() { return cpuSockets; }
    public void setCpuSockets(List<Object> value) { this.cpuSockets = value; }
    public Boolean getWaterCooled() { return waterCooled; }
    public void setWaterCooled(Boolean value) { this.waterCooled = value; }
    public Double getRadiatorSize() { return radiatorSize; }
    public void setRadiatorSize(Double value) { this.radiatorSize = value; }
    public Boolean getFanless() { return fanless; }
    public void setFanless(Boolean value) { this.fanless = value; }
    public Double getFanSize() { return fanSize; }
    public void setFanSize(Double value) { this.fanSize = value; }
    public Double getFanQuantity() { return fanQuantity; }
    public void setFanQuantity(Double value) { this.fanQuantity = value; }

    @Override
    public Map<String, Object> specificationValues() {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put("weight", weight);
        values.put("min_fan_rpm", minFanRpm);
        values.put("max_fan_rpm", maxFanRpm);
        values.put("min_noise_level", minNoiseLevel);
        values.put("max_noise_level", maxNoiseLevel);
        values.put("color", color);
        values.put("lighting", lighting);
        values.put("height", height);
        values.put("cpu_sockets", cpuSockets);
        values.put("water_cooled", waterCooled);
        values.put("radiator_size", radiatorSize);
        values.put("fanless", fanless);
        values.put("fan_size", fanSize);
        values.put("fan_quantity", fanQuantity);
        values.values().removeIf(java.util.Objects::isNull);
        return values;
    }

    @Override
    public void applySpecifications(Map<String, Object> values) {
        SpecificationValues.checkKeys(values, java.util.Set.of("weight", "min_fan_rpm", "max_fan_rpm", "min_noise_level", "max_noise_level", "color", "lighting", "height", "cpu_sockets", "water_cooled", "radiator_size", "fanless", "fan_size", "fan_quantity"));
        if (values.containsKey("weight")) weight = SpecificationValues.number(values.get("weight"), "weight");
        if (values.containsKey("min_fan_rpm")) minFanRpm = SpecificationValues.number(values.get("min_fan_rpm"), "min_fan_rpm");
        if (values.containsKey("max_fan_rpm")) maxFanRpm = SpecificationValues.number(values.get("max_fan_rpm"), "max_fan_rpm");
        if (values.containsKey("min_noise_level")) minNoiseLevel = SpecificationValues.number(values.get("min_noise_level"), "min_noise_level");
        if (values.containsKey("max_noise_level")) maxNoiseLevel = SpecificationValues.number(values.get("max_noise_level"), "max_noise_level");
        if (values.containsKey("color")) color = SpecificationValues.array(values.get("color"), "color");
        if (values.containsKey("lighting")) lighting = SpecificationValues.array(values.get("lighting"), "lighting");
        if (values.containsKey("height")) height = SpecificationValues.number(values.get("height"), "height");
        if (values.containsKey("cpu_sockets")) cpuSockets = SpecificationValues.array(values.get("cpu_sockets"), "cpu_sockets");
        if (values.containsKey("water_cooled")) waterCooled = SpecificationValues.bool(values.get("water_cooled"), "water_cooled");
        if (values.containsKey("radiator_size")) radiatorSize = SpecificationValues.number(values.get("radiator_size"), "radiator_size");
        if (values.containsKey("fanless")) fanless = SpecificationValues.bool(values.get("fanless"), "fanless");
        if (values.containsKey("fan_size")) fanSize = SpecificationValues.number(values.get("fan_size"), "fan_size");
        if (values.containsKey("fan_quantity")) fanQuantity = SpecificationValues.number(values.get("fan_quantity"), "fan_quantity");
    }
}
