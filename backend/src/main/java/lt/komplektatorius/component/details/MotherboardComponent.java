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

/** Specifications from BuildCores Motherboard; source revision is recorded with the bundled dataset. */
@Entity
@Table(name = "motherboard_components")
public class MotherboardComponent extends Component {
    public MotherboardComponent() { setCategory(ComponentCategory.MOTHERBOARD); }

    @Column(name = "spec_weight")
    private Double weight;

    @Column(name = "spec_socket", columnDefinition = "text")
    private String socket;

    @Column(name = "spec_form_factor", columnDefinition = "text")
    private String formFactor;

    @Column(name = "spec_chipset", columnDefinition = "text")
    private String chipset;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_memory", columnDefinition = "jsonb")
    private Map<String, Object> memory;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_color", columnDefinition = "jsonb")
    private List<Object> color;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_lighting", columnDefinition = "jsonb")
    private List<Object> lighting;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_pcie_slots", columnDefinition = "jsonb")
    private List<Object> pcieSlots;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_m2_slots", columnDefinition = "jsonb")
    private List<Object> m2Slots;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_storage_devices", columnDefinition = "jsonb")
    private Map<String, Object> storageDevices;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_onboard_ethernet", columnDefinition = "jsonb")
    private List<Object> onboardEthernet;

    @Column(name = "spec_wireless_networking", columnDefinition = "text")
    private String wirelessNetworking;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_usb_headers", columnDefinition = "jsonb")
    private Map<String, Object> usbHeaders;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_fan_headers", columnDefinition = "jsonb")
    private Map<String, Object> fanHeaders;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_rgb_headers", columnDefinition = "jsonb")
    private Map<String, Object> rgbHeaders;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_front_panel_headers", columnDefinition = "jsonb")
    private Map<String, Object> frontPanelHeaders;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_other_headers", columnDefinition = "jsonb")
    private Map<String, Object> otherHeaders;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_power_connectors", columnDefinition = "jsonb")
    private Map<String, Object> powerConnectors;

    @Column(name = "spec_ecc_support")
    private Boolean eccSupport;

    @Column(name = "spec_raid_support")
    private Boolean raidSupport;

    @Column(name = "spec_back_connect_connectors")
    private Boolean backConnectConnectors;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_bios_features", columnDefinition = "jsonb")
    private Map<String, Object> biosFeatures;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_audio", columnDefinition = "jsonb")
    private Map<String, Object> audio;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_back_panel_ports", columnDefinition = "jsonb")
    private List<Object> backPanelPorts;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spec_display_outputs", columnDefinition = "jsonb")
    private List<Object> displayOutputs;

    public Double getWeight() { return weight; }
    public void setWeight(Double value) { this.weight = value; }
    public String getSocket() { return socket; }
    public void setSocket(String value) { this.socket = value; }
    public String getFormFactor() { return formFactor; }
    public void setFormFactor(String value) { this.formFactor = value; }
    public String getChipset() { return chipset; }
    public void setChipset(String value) { this.chipset = value; }
    public Map<String, Object> getMemory() { return memory; }
    public void setMemory(Map<String, Object> value) { this.memory = value; }
    public List<Object> getColor() { return color; }
    public void setColor(List<Object> value) { this.color = value; }
    public List<Object> getLighting() { return lighting; }
    public void setLighting(List<Object> value) { this.lighting = value; }
    public List<Object> getPcieSlots() { return pcieSlots; }
    public void setPcieSlots(List<Object> value) { this.pcieSlots = value; }
    public List<Object> getM2Slots() { return m2Slots; }
    public void setM2Slots(List<Object> value) { this.m2Slots = value; }
    public Map<String, Object> getStorageDevices() { return storageDevices; }
    public void setStorageDevices(Map<String, Object> value) { this.storageDevices = value; }
    public List<Object> getOnboardEthernet() { return onboardEthernet; }
    public void setOnboardEthernet(List<Object> value) { this.onboardEthernet = value; }
    public String getWirelessNetworking() { return wirelessNetworking; }
    public void setWirelessNetworking(String value) { this.wirelessNetworking = value; }
    public Map<String, Object> getUsbHeaders() { return usbHeaders; }
    public void setUsbHeaders(Map<String, Object> value) { this.usbHeaders = value; }
    public Map<String, Object> getFanHeaders() { return fanHeaders; }
    public void setFanHeaders(Map<String, Object> value) { this.fanHeaders = value; }
    public Map<String, Object> getRgbHeaders() { return rgbHeaders; }
    public void setRgbHeaders(Map<String, Object> value) { this.rgbHeaders = value; }
    public Map<String, Object> getFrontPanelHeaders() { return frontPanelHeaders; }
    public void setFrontPanelHeaders(Map<String, Object> value) { this.frontPanelHeaders = value; }
    public Map<String, Object> getOtherHeaders() { return otherHeaders; }
    public void setOtherHeaders(Map<String, Object> value) { this.otherHeaders = value; }
    public Map<String, Object> getPowerConnectors() { return powerConnectors; }
    public void setPowerConnectors(Map<String, Object> value) { this.powerConnectors = value; }
    public Boolean getEccSupport() { return eccSupport; }
    public void setEccSupport(Boolean value) { this.eccSupport = value; }
    public Boolean getRaidSupport() { return raidSupport; }
    public void setRaidSupport(Boolean value) { this.raidSupport = value; }
    public Boolean getBackConnectConnectors() { return backConnectConnectors; }
    public void setBackConnectConnectors(Boolean value) { this.backConnectConnectors = value; }
    public Map<String, Object> getBiosFeatures() { return biosFeatures; }
    public void setBiosFeatures(Map<String, Object> value) { this.biosFeatures = value; }
    public Map<String, Object> getAudio() { return audio; }
    public void setAudio(Map<String, Object> value) { this.audio = value; }
    public List<Object> getBackPanelPorts() { return backPanelPorts; }
    public void setBackPanelPorts(List<Object> value) { this.backPanelPorts = value; }
    public List<Object> getDisplayOutputs() { return displayOutputs; }
    public void setDisplayOutputs(List<Object> value) { this.displayOutputs = value; }

    @Override
    public Map<String, Object> specificationValues() {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put("weight", weight);
        values.put("socket", socket);
        values.put("form_factor", formFactor);
        values.put("chipset", chipset);
        values.put("memory", memory);
        values.put("color", color);
        values.put("lighting", lighting);
        values.put("pcie_slots", pcieSlots);
        values.put("m2_slots", m2Slots);
        values.put("storage_devices", storageDevices);
        values.put("onboard_ethernet", onboardEthernet);
        values.put("wireless_networking", wirelessNetworking);
        values.put("usb_headers", usbHeaders);
        values.put("fan_headers", fanHeaders);
        values.put("rgb_headers", rgbHeaders);
        values.put("front_panel_headers", frontPanelHeaders);
        values.put("other_headers", otherHeaders);
        values.put("power_connectors", powerConnectors);
        values.put("ecc_support", eccSupport);
        values.put("raid_support", raidSupport);
        values.put("back_connect_connectors", backConnectConnectors);
        values.put("bios_features", biosFeatures);
        values.put("audio", audio);
        values.put("back_panel_ports", backPanelPorts);
        values.put("display_outputs", displayOutputs);
        values.values().removeIf(java.util.Objects::isNull);
        return values;
    }

    @Override
    public void applySpecifications(Map<String, Object> values) {
        SpecificationValues.checkKeys(values, java.util.Set.of("weight", "socket", "form_factor", "chipset", "memory", "color", "lighting", "pcie_slots", "m2_slots", "storage_devices", "onboard_ethernet", "wireless_networking", "usb_headers", "fan_headers", "rgb_headers", "front_panel_headers", "other_headers", "power_connectors", "ecc_support", "raid_support", "back_connect_connectors", "bios_features", "audio", "back_panel_ports", "display_outputs"));
        if (values.containsKey("weight")) weight = SpecificationValues.number(values.get("weight"), "weight");
        if (values.containsKey("socket")) socket = SpecificationValues.text(values.get("socket"), "socket");
        if (values.containsKey("form_factor")) formFactor = SpecificationValues.text(values.get("form_factor"), "form_factor");
        if (values.containsKey("chipset")) chipset = SpecificationValues.text(values.get("chipset"), "chipset");
        if (values.containsKey("memory")) memory = SpecificationValues.object(values.get("memory"), "memory");
        if (values.containsKey("color")) color = SpecificationValues.array(values.get("color"), "color");
        if (values.containsKey("lighting")) lighting = SpecificationValues.array(values.get("lighting"), "lighting");
        if (values.containsKey("pcie_slots")) pcieSlots = SpecificationValues.array(values.get("pcie_slots"), "pcie_slots");
        if (values.containsKey("m2_slots")) m2Slots = SpecificationValues.array(values.get("m2_slots"), "m2_slots");
        if (values.containsKey("storage_devices")) storageDevices = SpecificationValues.object(values.get("storage_devices"), "storage_devices");
        if (values.containsKey("onboard_ethernet")) onboardEthernet = SpecificationValues.array(values.get("onboard_ethernet"), "onboard_ethernet");
        if (values.containsKey("wireless_networking")) wirelessNetworking = SpecificationValues.text(values.get("wireless_networking"), "wireless_networking");
        if (values.containsKey("usb_headers")) usbHeaders = SpecificationValues.object(values.get("usb_headers"), "usb_headers");
        if (values.containsKey("fan_headers")) fanHeaders = SpecificationValues.object(values.get("fan_headers"), "fan_headers");
        if (values.containsKey("rgb_headers")) rgbHeaders = SpecificationValues.object(values.get("rgb_headers"), "rgb_headers");
        if (values.containsKey("front_panel_headers")) frontPanelHeaders = SpecificationValues.object(values.get("front_panel_headers"), "front_panel_headers");
        if (values.containsKey("other_headers")) otherHeaders = SpecificationValues.object(values.get("other_headers"), "other_headers");
        if (values.containsKey("power_connectors")) powerConnectors = SpecificationValues.object(values.get("power_connectors"), "power_connectors");
        if (values.containsKey("ecc_support")) eccSupport = SpecificationValues.bool(values.get("ecc_support"), "ecc_support");
        if (values.containsKey("raid_support")) raidSupport = SpecificationValues.bool(values.get("raid_support"), "raid_support");
        if (values.containsKey("back_connect_connectors")) backConnectConnectors = SpecificationValues.bool(values.get("back_connect_connectors"), "back_connect_connectors");
        if (values.containsKey("bios_features")) biosFeatures = SpecificationValues.object(values.get("bios_features"), "bios_features");
        if (values.containsKey("audio")) audio = SpecificationValues.object(values.get("audio"), "audio");
        if (values.containsKey("back_panel_ports")) backPanelPorts = SpecificationValues.array(values.get("back_panel_ports"), "back_panel_ports");
        if (values.containsKey("display_outputs")) displayOutputs = SpecificationValues.array(values.get("display_outputs"), "display_outputs");
    }
}
