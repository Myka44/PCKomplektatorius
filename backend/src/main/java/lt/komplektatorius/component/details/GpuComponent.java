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

/** Specifications from BuildCores GPU; source revision is recorded with the bundled dataset. */
@Entity
@Table(name = "gpu_components")
public class GpuComponent extends Component {
    public GpuComponent() { setCategory(ComponentCategory.GPU); }

    @Column(name = "spec_weight")
    private Double weight;

    @Column(name = "spec_chipset_manufacturer", columnDefinition = "text")
    private String chipsetManufacturer;

    @Column(name = "spec_chipset", columnDefinition = "text")
    private String chipset;

    @Column(name = "spec_core_count")
    private Double coreCount;

    @Column(name = "spec_core_base_clock")
    private Double coreBaseClock;

    @Column(name = "spec_core_boost_clock")
    private Double coreBoostClock;

    @Column(name = "spec_memory")
    private Double memory;

    @Column(name = "spec_memory_type", columnDefinition = "text")
    private String memoryType;

    @Column(name = "spec_effective_memory_clock")
    private Double effectiveMemoryClock;

    @Column(name = "spec_memory_bus")
    private Double memoryBus;

    @Column(name = "spec_tdp")
    private Double tdp;

    @Column(name = "spec_interface", columnDefinition = "text")
    private String busInterface;

    @Column(name = "spec_frame_sync", columnDefinition = "text")
    private String frameSync;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_color", columnDefinition = "jsonb")
    private List<Object> color;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_lighting", columnDefinition = "jsonb")
    private List<Object> lighting;

    @Column(name = "spec_length")
    private Double length;

    @Column(name = "spec_case_expansion_slot_width")
    private Double caseExpansionSlotWidth;

    @Column(name = "spec_total_slot_width")
    private Double totalSlotWidth;

    @Column(name = "spec_cooling", columnDefinition = "text")
    private String cooling;

    @Column(name = "spec_radiator_size")
    private Double radiatorSize;

    @Column(name = "spec_fan_size")
    private Double fanSize;

    @Column(name = "spec_fan_quantity")
    private Double fanQuantity;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_power_connectors", columnDefinition = "jsonb")
    private Map<String, Object> powerConnectors;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_video_outputs", columnDefinition = "jsonb")
    private Map<String, Object> videoOutputs;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_display_outputs", columnDefinition = "jsonb")
    private List<Object> displayOutputs;

    public Double getWeight() { return weight; }
    public void setWeight(Double value) { this.weight = value; }
    public String getChipsetManufacturer() { return chipsetManufacturer; }
    public void setChipsetManufacturer(String value) { this.chipsetManufacturer = value; }
    public String getChipset() { return chipset; }
    public void setChipset(String value) { this.chipset = value; }
    public Double getCoreCount() { return coreCount; }
    public void setCoreCount(Double value) { this.coreCount = value; }
    public Double getCoreBaseClock() { return coreBaseClock; }
    public void setCoreBaseClock(Double value) { this.coreBaseClock = value; }
    public Double getCoreBoostClock() { return coreBoostClock; }
    public void setCoreBoostClock(Double value) { this.coreBoostClock = value; }
    public Double getMemory() { return memory; }
    public void setMemory(Double value) { this.memory = value; }
    public String getMemoryType() { return memoryType; }
    public void setMemoryType(String value) { this.memoryType = value; }
    public Double getEffectiveMemoryClock() { return effectiveMemoryClock; }
    public void setEffectiveMemoryClock(Double value) { this.effectiveMemoryClock = value; }
    public Double getMemoryBus() { return memoryBus; }
    public void setMemoryBus(Double value) { this.memoryBus = value; }
    public Double getTdp() { return tdp; }
    public void setTdp(Double value) { this.tdp = value; }
    public String getBusInterface() { return busInterface; }
    public void setBusInterface(String value) { this.busInterface = value; }
    public String getFrameSync() { return frameSync; }
    public void setFrameSync(String value) { this.frameSync = value; }
    public List<Object> getColor() { return color; }
    public void setColor(List<Object> value) { this.color = value; }
    public List<Object> getLighting() { return lighting; }
    public void setLighting(List<Object> value) { this.lighting = value; }
    public Double getLength() { return length; }
    public void setLength(Double value) { this.length = value; }
    public Double getCaseExpansionSlotWidth() { return caseExpansionSlotWidth; }
    public void setCaseExpansionSlotWidth(Double value) { this.caseExpansionSlotWidth = value; }
    public Double getTotalSlotWidth() { return totalSlotWidth; }
    public void setTotalSlotWidth(Double value) { this.totalSlotWidth = value; }
    public String getCooling() { return cooling; }
    public void setCooling(String value) { this.cooling = value; }
    public Double getRadiatorSize() { return radiatorSize; }
    public void setRadiatorSize(Double value) { this.radiatorSize = value; }
    public Double getFanSize() { return fanSize; }
    public void setFanSize(Double value) { this.fanSize = value; }
    public Double getFanQuantity() { return fanQuantity; }
    public void setFanQuantity(Double value) { this.fanQuantity = value; }
    public Map<String, Object> getPowerConnectors() { return powerConnectors; }
    public void setPowerConnectors(Map<String, Object> value) { this.powerConnectors = value; }
    public Map<String, Object> getVideoOutputs() { return videoOutputs; }
    public void setVideoOutputs(Map<String, Object> value) { this.videoOutputs = value; }
    public List<Object> getDisplayOutputs() { return displayOutputs; }
    public void setDisplayOutputs(List<Object> value) { this.displayOutputs = value; }

    @Override
    public Map<String, Object> specificationValues() {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put("weight", weight);
        values.put("chipset_manufacturer", chipsetManufacturer);
        values.put("chipset", chipset);
        values.put("core_count", coreCount);
        values.put("core_base_clock", coreBaseClock);
        values.put("core_boost_clock", coreBoostClock);
        values.put("memory", memory);
        values.put("memory_type", memoryType);
        values.put("effective_memory_clock", effectiveMemoryClock);
        values.put("memory_bus", memoryBus);
        values.put("tdp", tdp);
        values.put("interface", busInterface);
        values.put("frame_sync", frameSync);
        values.put("color", color);
        values.put("lighting", lighting);
        values.put("length", length);
        values.put("case_expansion_slot_width", caseExpansionSlotWidth);
        values.put("total_slot_width", totalSlotWidth);
        values.put("cooling", cooling);
        values.put("radiator_size", radiatorSize);
        values.put("fan_size", fanSize);
        values.put("fan_quantity", fanQuantity);
        values.put("power_connectors", powerConnectors);
        values.put("video_outputs", videoOutputs);
        values.put("display_outputs", displayOutputs);
        values.values().removeIf(java.util.Objects::isNull);
        return values;
    }

    @Override
    public void applySpecifications(Map<String, Object> values) {
        SpecificationValues.checkKeys(values, java.util.Set.of("weight", "chipset_manufacturer", "chipset", "core_count", "core_base_clock", "core_boost_clock", "memory", "memory_type", "effective_memory_clock", "memory_bus", "tdp", "interface", "frame_sync", "color", "lighting", "length", "case_expansion_slot_width", "total_slot_width", "cooling", "radiator_size", "fan_size", "fan_quantity", "power_connectors", "video_outputs", "display_outputs"));
        if (values.containsKey("weight")) weight = SpecificationValues.number(values.get("weight"), "weight");
        if (values.containsKey("chipset_manufacturer")) chipsetManufacturer = SpecificationValues.text(values.get("chipset_manufacturer"), "chipset_manufacturer");
        if (values.containsKey("chipset")) chipset = SpecificationValues.text(values.get("chipset"), "chipset");
        if (values.containsKey("core_count")) coreCount = SpecificationValues.number(values.get("core_count"), "core_count");
        if (values.containsKey("core_base_clock")) coreBaseClock = SpecificationValues.number(values.get("core_base_clock"), "core_base_clock");
        if (values.containsKey("core_boost_clock")) coreBoostClock = SpecificationValues.number(values.get("core_boost_clock"), "core_boost_clock");
        if (values.containsKey("memory")) memory = SpecificationValues.number(values.get("memory"), "memory");
        if (values.containsKey("memory_type")) memoryType = SpecificationValues.text(values.get("memory_type"), "memory_type");
        if (values.containsKey("effective_memory_clock")) effectiveMemoryClock = SpecificationValues.number(values.get("effective_memory_clock"), "effective_memory_clock");
        if (values.containsKey("memory_bus")) memoryBus = SpecificationValues.number(values.get("memory_bus"), "memory_bus");
        if (values.containsKey("tdp")) tdp = SpecificationValues.number(values.get("tdp"), "tdp");
        if (values.containsKey("interface")) busInterface = SpecificationValues.text(values.get("interface"), "interface");
        if (values.containsKey("frame_sync")) frameSync = SpecificationValues.text(values.get("frame_sync"), "frame_sync");
        if (values.containsKey("color")) color = SpecificationValues.array(values.get("color"), "color");
        if (values.containsKey("lighting")) lighting = SpecificationValues.array(values.get("lighting"), "lighting");
        if (values.containsKey("length")) length = SpecificationValues.number(values.get("length"), "length");
        if (values.containsKey("case_expansion_slot_width")) caseExpansionSlotWidth = SpecificationValues.number(values.get("case_expansion_slot_width"), "case_expansion_slot_width");
        if (values.containsKey("total_slot_width")) totalSlotWidth = SpecificationValues.number(values.get("total_slot_width"), "total_slot_width");
        if (values.containsKey("cooling")) cooling = SpecificationValues.text(values.get("cooling"), "cooling");
        if (values.containsKey("radiator_size")) radiatorSize = SpecificationValues.number(values.get("radiator_size"), "radiator_size");
        if (values.containsKey("fan_size")) fanSize = SpecificationValues.number(values.get("fan_size"), "fan_size");
        if (values.containsKey("fan_quantity")) fanQuantity = SpecificationValues.number(values.get("fan_quantity"), "fan_quantity");
        if (values.containsKey("power_connectors")) powerConnectors = SpecificationValues.object(values.get("power_connectors"), "power_connectors");
        if (values.containsKey("video_outputs")) videoOutputs = SpecificationValues.object(values.get("video_outputs"), "video_outputs");
        if (values.containsKey("display_outputs")) displayOutputs = SpecificationValues.array(values.get("display_outputs"), "display_outputs");
    }
}
