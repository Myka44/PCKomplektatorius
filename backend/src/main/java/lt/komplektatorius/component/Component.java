package lt.komplektatorius.component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import java.util.Map;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import lt.komplektatorius.common.model.BaseEntity;

@Entity
@Table(name = "components")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Component extends BaseEntity {
    @Column(nullable = false, length = 512)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ComponentCategory category;

    @Column(nullable = false, length = 120)
    private String manufacturer;

    @Column(nullable = false, length = 512)
    private String model;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(name = "power_watts")
    private Integer powerWatts;

    @Column(name = "opendb_id", unique = true)
    private UUID opendbId;

    @Column(name = "source_revision", length = 40)
    private String sourceRevision;

    @Column(name = "source_url", columnDefinition = "text")
    private String sourceUrl;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> metadata;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> identifiers;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "product_information", columnDefinition = "jsonb")
    private Map<String, Object> productInformation;

    public abstract Map<String, Object> specificationValues();
    public abstract void applySpecifications(Map<String, Object> values);

    public UUID getOpendbId() { return opendbId; }
    public String getSourceRevision() { return sourceRevision; }
    public String getSourceUrl() { return sourceUrl; }
    public Map<String, Object> getMetadata() { return metadata; }
    public Map<String, Object> getIdentifiers() { return identifiers; }
    public Map<String, Object> getProductInformation() { return productInformation; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public ComponentCategory getCategory() { return category; }
    public void setCategory(ComponentCategory category) { this.category = category; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getPowerWatts() { return powerWatts; }
    public void setPowerWatts(Integer powerWatts) { this.powerWatts = powerWatts; }
}

