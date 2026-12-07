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

/** Specifications from BuildCores PCCase; source revision is recorded with the bundled dataset. */
@Entity
@Table(name = "case_components")
public class CaseComponent extends Component {
    public CaseComponent() { setCategory(ComponentCategory.CASE); }

    @Column(name = "spec_form_factor", columnDefinition = "text")
    private String formFactor;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_supported_motherboard_form_factors", columnDefinition = "jsonb")
    private List<Object> supportedMotherboardFormFactors;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_color", columnDefinition = "jsonb")
    private List<Object> color;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_lighting", columnDefinition = "jsonb")
    private List<Object> lighting;

    @Column(name = "spec_power_supply", columnDefinition = "text")
    private String powerSupply;

    @Column(name = "spec_power_supply_included")
    private Boolean powerSupplyIncluded;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_supported_power_supply_form_factors", columnDefinition = "jsonb")
    private List<Object> supportedPowerSupplyFormFactors;

    @Column(name = "spec_side_panel", columnDefinition = "text")
    private String sidePanel;

    @Column(name = "spec_has_transparent_side_panel")
    private Boolean hasTransparentSidePanel;

    @Column(name = "spec_front_panel_usb", columnDefinition = "text")
    private String frontPanelUsb;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_front_usb_ports", columnDefinition = "jsonb")
    private List<Object> frontUsbPorts;

    @Column(name = "spec_max_video_card_length")
    private Double maxVideoCardLength;

    @Column(name = "spec_max_cpu_cooler_height")
    private Double maxCpuCoolerHeight;

    @Column(name = "spec_max_psu_length")
    private Double maxPsuLength;

    @Column(name = "spec_internal_3_5_bays")
    private Double internal35Bays;

    @Column(name = "spec_internal_2_5_bays")
    private Double internal25Bays;

    @Column(name = "spec_external_3_5_bays")
    private Double external35Bays;

    @Column(name = "spec_external_5_25_bays")
    private Double external525Bays;

    @Column(name = "spec_power_supply_shroud")
    private Boolean powerSupplyShroud;

    @Column(name = "spec_expansion_slots")
    private Double expansionSlots;

    @Column(name = "spec_riser_expansion_slots")
    private Double riserExpansionSlots;

    @Column(name = "spec_supports_rear_connecting_motherboard")
    private Boolean supportsRearConnectingMotherboard;

    @Column(name = "spec_dimensions", columnDefinition = "text")
    private String dimensions;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_dimensions_mm", columnDefinition = "jsonb")
    private Map<String, Object> dimensionsMm;

    @Column(name = "spec_volume")
    private Double volume;

    @Column(name = "spec_weight")
    private Double weight;

    public String getFormFactor() { return formFactor; }
    public void setFormFactor(String value) { this.formFactor = value; }
    public List<Object> getSupportedMotherboardFormFactors() { return supportedMotherboardFormFactors; }
    public void setSupportedMotherboardFormFactors(List<Object> value) { this.supportedMotherboardFormFactors = value; }
    public List<Object> getColor() { return color; }
    public void setColor(List<Object> value) { this.color = value; }
    public List<Object> getLighting() { return lighting; }
    public void setLighting(List<Object> value) { this.lighting = value; }
    public String getPowerSupply() { return powerSupply; }
    public void setPowerSupply(String value) { this.powerSupply = value; }
    public Boolean getPowerSupplyIncluded() { return powerSupplyIncluded; }
    public void setPowerSupplyIncluded(Boolean value) { this.powerSupplyIncluded = value; }
    public List<Object> getSupportedPowerSupplyFormFactors() { return supportedPowerSupplyFormFactors; }
    public void setSupportedPowerSupplyFormFactors(List<Object> value) { this.supportedPowerSupplyFormFactors = value; }
    public String getSidePanel() { return sidePanel; }
    public void setSidePanel(String value) { this.sidePanel = value; }
    public Boolean getHasTransparentSidePanel() { return hasTransparentSidePanel; }
    public void setHasTransparentSidePanel(Boolean value) { this.hasTransparentSidePanel = value; }
    public String getFrontPanelUsb() { return frontPanelUsb; }
    public void setFrontPanelUsb(String value) { this.frontPanelUsb = value; }
    public List<Object> getFrontUsbPorts() { return frontUsbPorts; }
    public void setFrontUsbPorts(List<Object> value) { this.frontUsbPorts = value; }
    public Double getMaxVideoCardLength() { return maxVideoCardLength; }
    public void setMaxVideoCardLength(Double value) { this.maxVideoCardLength = value; }
    public Double getMaxCpuCoolerHeight() { return maxCpuCoolerHeight; }
    public void setMaxCpuCoolerHeight(Double value) { this.maxCpuCoolerHeight = value; }
    public Double getMaxPsuLength() { return maxPsuLength; }
    public void setMaxPsuLength(Double value) { this.maxPsuLength = value; }
    public Double getInternal35Bays() { return internal35Bays; }
    public void setInternal35Bays(Double value) { this.internal35Bays = value; }
    public Double getInternal25Bays() { return internal25Bays; }
    public void setInternal25Bays(Double value) { this.internal25Bays = value; }
    public Double getExternal35Bays() { return external35Bays; }
    public void setExternal35Bays(Double value) { this.external35Bays = value; }
    public Double getExternal525Bays() { return external525Bays; }
    public void setExternal525Bays(Double value) { this.external525Bays = value; }
    public Boolean getPowerSupplyShroud() { return powerSupplyShroud; }
    public void setPowerSupplyShroud(Boolean value) { this.powerSupplyShroud = value; }
    public Double getExpansionSlots() { return expansionSlots; }
    public void setExpansionSlots(Double value) { this.expansionSlots = value; }
    public Double getRiserExpansionSlots() { return riserExpansionSlots; }
    public void setRiserExpansionSlots(Double value) { this.riserExpansionSlots = value; }
    public Boolean getSupportsRearConnectingMotherboard() { return supportsRearConnectingMotherboard; }
    public void setSupportsRearConnectingMotherboard(Boolean value) { this.supportsRearConnectingMotherboard = value; }
    public String getDimensions() { return dimensions; }
    public void setDimensions(String value) { this.dimensions = value; }
    public Map<String, Object> getDimensionsMm() { return dimensionsMm; }
    public void setDimensionsMm(Map<String, Object> value) { this.dimensionsMm = value; }
    public Double getVolume() { return volume; }
    public void setVolume(Double value) { this.volume = value; }
    public Double getWeight() { return weight; }
    public void setWeight(Double value) { this.weight = value; }

    @Override
    public Map<String, Object> specificationValues() {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put("form_factor", formFactor);
        values.put("supported_motherboard_form_factors", supportedMotherboardFormFactors);
        values.put("color", color);
        values.put("lighting", lighting);
        values.put("power_supply", powerSupply);
        values.put("power_supply_included", powerSupplyIncluded);
        values.put("supported_power_supply_form_factors", supportedPowerSupplyFormFactors);
        values.put("side_panel", sidePanel);
        values.put("has_transparent_side_panel", hasTransparentSidePanel);
        values.put("front_panel_usb", frontPanelUsb);
        values.put("front_usb_ports", frontUsbPorts);
        values.put("max_video_card_length", maxVideoCardLength);
        values.put("max_cpu_cooler_height", maxCpuCoolerHeight);
        values.put("max_psu_length", maxPsuLength);
        values.put("internal_3_5_bays", internal35Bays);
        values.put("internal_2_5_bays", internal25Bays);
        values.put("external_3_5_bays", external35Bays);
        values.put("external_5_25_bays", external525Bays);
        values.put("power_supply_shroud", powerSupplyShroud);
        values.put("expansion_slots", expansionSlots);
        values.put("riser_expansion_slots", riserExpansionSlots);
        values.put("supports_rear_connecting_motherboard", supportsRearConnectingMotherboard);
        values.put("dimensions", dimensions);
        values.put("dimensions_mm", dimensionsMm);
        values.put("volume", volume);
        values.put("weight", weight);
        values.values().removeIf(java.util.Objects::isNull);
        return values;
    }

    @Override
    public void applySpecifications(Map<String, Object> values) {
        SpecificationValues.checkKeys(values, java.util.Set.of("form_factor", "supported_motherboard_form_factors", "color", "lighting", "power_supply", "power_supply_included", "supported_power_supply_form_factors", "side_panel", "has_transparent_side_panel", "front_panel_usb", "front_usb_ports", "max_video_card_length", "max_cpu_cooler_height", "max_psu_length", "internal_3_5_bays", "internal_2_5_bays", "external_3_5_bays", "external_5_25_bays", "power_supply_shroud", "expansion_slots", "riser_expansion_slots", "supports_rear_connecting_motherboard", "dimensions", "dimensions_mm", "volume", "weight"));
        if (values.containsKey("form_factor")) formFactor = SpecificationValues.text(values.get("form_factor"), "form_factor");
        if (values.containsKey("supported_motherboard_form_factors")) supportedMotherboardFormFactors = SpecificationValues.array(values.get("supported_motherboard_form_factors"), "supported_motherboard_form_factors");
        if (values.containsKey("color")) color = SpecificationValues.array(values.get("color"), "color");
        if (values.containsKey("lighting")) lighting = SpecificationValues.array(values.get("lighting"), "lighting");
        if (values.containsKey("power_supply")) powerSupply = SpecificationValues.text(values.get("power_supply"), "power_supply");
        if (values.containsKey("power_supply_included")) powerSupplyIncluded = SpecificationValues.bool(values.get("power_supply_included"), "power_supply_included");
        if (values.containsKey("supported_power_supply_form_factors")) supportedPowerSupplyFormFactors = SpecificationValues.array(values.get("supported_power_supply_form_factors"), "supported_power_supply_form_factors");
        if (values.containsKey("side_panel")) sidePanel = SpecificationValues.text(values.get("side_panel"), "side_panel");
        if (values.containsKey("has_transparent_side_panel")) hasTransparentSidePanel = SpecificationValues.bool(values.get("has_transparent_side_panel"), "has_transparent_side_panel");
        if (values.containsKey("front_panel_usb")) frontPanelUsb = SpecificationValues.text(values.get("front_panel_usb"), "front_panel_usb");
        if (values.containsKey("front_usb_ports")) frontUsbPorts = SpecificationValues.array(values.get("front_usb_ports"), "front_usb_ports");
        if (values.containsKey("max_video_card_length")) maxVideoCardLength = SpecificationValues.number(values.get("max_video_card_length"), "max_video_card_length");
        if (values.containsKey("max_cpu_cooler_height")) maxCpuCoolerHeight = SpecificationValues.number(values.get("max_cpu_cooler_height"), "max_cpu_cooler_height");
        if (values.containsKey("max_psu_length")) maxPsuLength = SpecificationValues.number(values.get("max_psu_length"), "max_psu_length");
        if (values.containsKey("internal_3_5_bays")) internal35Bays = SpecificationValues.number(values.get("internal_3_5_bays"), "internal_3_5_bays");
        if (values.containsKey("internal_2_5_bays")) internal25Bays = SpecificationValues.number(values.get("internal_2_5_bays"), "internal_2_5_bays");
        if (values.containsKey("external_3_5_bays")) external35Bays = SpecificationValues.number(values.get("external_3_5_bays"), "external_3_5_bays");
        if (values.containsKey("external_5_25_bays")) external525Bays = SpecificationValues.number(values.get("external_5_25_bays"), "external_5_25_bays");
        if (values.containsKey("power_supply_shroud")) powerSupplyShroud = SpecificationValues.bool(values.get("power_supply_shroud"), "power_supply_shroud");
        if (values.containsKey("expansion_slots")) expansionSlots = SpecificationValues.number(values.get("expansion_slots"), "expansion_slots");
        if (values.containsKey("riser_expansion_slots")) riserExpansionSlots = SpecificationValues.number(values.get("riser_expansion_slots"), "riser_expansion_slots");
        if (values.containsKey("supports_rear_connecting_motherboard")) supportsRearConnectingMotherboard = SpecificationValues.bool(values.get("supports_rear_connecting_motherboard"), "supports_rear_connecting_motherboard");
        if (values.containsKey("dimensions")) dimensions = SpecificationValues.text(values.get("dimensions"), "dimensions");
        if (values.containsKey("dimensions_mm")) dimensionsMm = SpecificationValues.object(values.get("dimensions_mm"), "dimensions_mm");
        if (values.containsKey("volume")) volume = SpecificationValues.number(values.get("volume"), "volume");
        if (values.containsKey("weight")) weight = SpecificationValues.number(values.get("weight"), "weight");
    }
}
