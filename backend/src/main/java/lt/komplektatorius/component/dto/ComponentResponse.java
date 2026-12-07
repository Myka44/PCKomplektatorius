package lt.komplektatorius.component.dto;

import java.time.Instant;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.Map;
import lt.komplektatorius.component.ComponentCategory;

public record ComponentResponse(UUID id, String name, ComponentCategory category, String manufacturer,
                                String model, String description, Integer powerWatts,
                                Instant createdAt, Instant updatedAt, CatalogOffer cheapestOffer, Integer offerCount,
                                Map<String, Object> specifications, Source source) {
    public ComponentResponse(UUID id, String name, ComponentCategory category, String manufacturer,
                             String model, String description, Integer powerWatts, Instant createdAt, Instant updatedAt) {
        this(id, name, category, manufacturer, model, description, powerWatts, createdAt, updatedAt, null, null, Map.of(), null);
    }

    public record CatalogOffer(BigDecimal priceEur, String supplierName) {}
    public record Source(UUID opendbId, String revision, String url, String license, String manufacturerUrl) {}
}

