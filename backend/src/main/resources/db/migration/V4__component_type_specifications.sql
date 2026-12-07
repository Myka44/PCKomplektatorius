-- Additive migration: existing configurations, component IDs and offers are preserved.
ALTER TABLE components ALTER COLUMN name TYPE VARCHAR(512);
ALTER TABLE components ALTER COLUMN manufacturer TYPE VARCHAR(120);
ALTER TABLE components ALTER COLUMN model TYPE VARCHAR(512);
ALTER TABLE components DROP CONSTRAINT uk_component_identity;
ALTER TABLE components ADD COLUMN opendb_id UUID UNIQUE;
ALTER TABLE components ADD COLUMN source_revision VARCHAR(40);
ALTER TABLE components ADD COLUMN source_url TEXT;
ALTER TABLE components ADD COLUMN metadata JSONB;
ALTER TABLE components ADD COLUMN identifiers JSONB;
ALTER TABLE components ADD COLUMN product_information JSONB;
CREATE UNIQUE INDEX uk_local_component_identity ON components(manufacturer, model, category) WHERE opendb_id IS NULL;
CREATE TABLE cpu_components (
    id UUID PRIMARY KEY REFERENCES components(id) ON DELETE CASCADE,
    spec_weight DOUBLE PRECISION,
    spec_series TEXT,
    spec_microarchitecture TEXT,
    spec_core_family TEXT,
    spec_socket TEXT,
    spec_cores JSONB,
    spec_clocks JSONB,
    spec_cache JSONB,
    spec_specifications JSONB
);
INSERT INTO cpu_components(id) SELECT id FROM components WHERE category = 'CPU';
CREATE INDEX idx_cpu_components_socket ON cpu_components(spec_socket);
CREATE TABLE gpu_components (
    id UUID PRIMARY KEY REFERENCES components(id) ON DELETE CASCADE,
    spec_weight DOUBLE PRECISION,
    spec_chipset_manufacturer TEXT,
    spec_chipset TEXT,
    spec_core_count DOUBLE PRECISION,
    spec_core_base_clock DOUBLE PRECISION,
    spec_core_boost_clock DOUBLE PRECISION,
    spec_memory DOUBLE PRECISION,
    spec_memory_type TEXT,
    spec_effective_memory_clock DOUBLE PRECISION,
    spec_memory_bus DOUBLE PRECISION,
    spec_tdp DOUBLE PRECISION,
    spec_interface TEXT,
    spec_frame_sync TEXT,
    spec_color JSONB,
    spec_lighting JSONB,
    spec_length DOUBLE PRECISION,
    spec_case_expansion_slot_width DOUBLE PRECISION,
    spec_total_slot_width DOUBLE PRECISION,
    spec_cooling TEXT,
    spec_radiator_size DOUBLE PRECISION,
    spec_fan_size DOUBLE PRECISION,
    spec_fan_quantity DOUBLE PRECISION,
    spec_power_connectors JSONB,
    spec_video_outputs JSONB,
    spec_display_outputs JSONB
);
INSERT INTO gpu_components(id) SELECT id FROM components WHERE category = 'GPU';
CREATE INDEX idx_gpu_components_chipset ON gpu_components(spec_chipset);
CREATE INDEX idx_gpu_components_memory ON gpu_components(spec_memory);
CREATE TABLE motherboard_components (
    id UUID PRIMARY KEY REFERENCES components(id) ON DELETE CASCADE,
    spec_weight DOUBLE PRECISION,
    spec_socket TEXT,
    spec_form_factor TEXT,
    spec_chipset TEXT,
    spec_memory JSONB,
    spec_color JSONB,
    spec_lighting JSONB,
    spec_pcie_slots JSONB,
    spec_m2_slots JSONB,
    spec_storage_devices JSONB,
    spec_onboard_ethernet JSONB,
    spec_wireless_networking TEXT,
    spec_usb_headers JSONB,
    spec_fan_headers JSONB,
    spec_rgb_headers JSONB,
    spec_front_panel_headers JSONB,
    spec_other_headers JSONB,
    spec_power_connectors JSONB,
    spec_ecc_support BOOLEAN,
    spec_raid_support BOOLEAN,
    spec_back_connect_connectors BOOLEAN,
    spec_bios_features JSONB,
    spec_audio JSONB,
    spec_back_panel_ports JSONB,
    spec_display_outputs JSONB
);
INSERT INTO motherboard_components(id) SELECT id FROM components WHERE category = 'MOTHERBOARD';
CREATE INDEX idx_motherboard_components_socket ON motherboard_components(spec_socket);
CREATE INDEX idx_motherboard_components_chipset ON motherboard_components(spec_chipset);
CREATE INDEX idx_motherboard_components_form_factor ON motherboard_components(spec_form_factor);
CREATE TABLE ram_components (
    id UUID PRIMARY KEY REFERENCES components(id) ON DELETE CASCADE,
    spec_weight DOUBLE PRECISION,
    spec_speed DOUBLE PRECISION,
    spec_ram_type TEXT,
    spec_profile_support JSONB,
    spec_form_factor TEXT,
    spec_modules JSONB,
    spec_capacity DOUBLE PRECISION,
    spec_color JSONB,
    spec_lighting JSONB,
    spec_cas_latency DOUBLE PRECISION,
    spec_timings TEXT,
    spec_voltage DOUBLE PRECISION,
    spec_ecc TEXT,
    spec_registered TEXT,
    spec_heat_spreader BOOLEAN,
    spec_rgb BOOLEAN,
    spec_height DOUBLE PRECISION
);
INSERT INTO ram_components(id) SELECT id FROM components WHERE category = 'RAM';
CREATE INDEX idx_ram_components_ram_type ON ram_components(spec_ram_type);
CREATE INDEX idx_ram_components_form_factor ON ram_components(spec_form_factor);
CREATE INDEX idx_ram_components_capacity ON ram_components(spec_capacity);
CREATE TABLE storage_components (
    id UUID PRIMARY KEY REFERENCES components(id) ON DELETE CASCADE,
    spec_weight DOUBLE PRECISION,
    spec_capacity DOUBLE PRECISION,
    spec_storage_type TEXT,
    spec_form_factor TEXT,
    spec_interface TEXT,
    spec_cache DOUBLE PRECISION,
    spec_nvme BOOLEAN,
    spec_lighting JSONB
);
INSERT INTO storage_components(id) SELECT id FROM components WHERE category = 'STORAGE';
CREATE INDEX idx_storage_components_storage_type ON storage_components(spec_storage_type);
CREATE INDEX idx_storage_components_form_factor ON storage_components(spec_form_factor);
CREATE INDEX idx_storage_components_capacity ON storage_components(spec_capacity);
CREATE TABLE psu_components (
    id UUID PRIMARY KEY REFERENCES components(id) ON DELETE CASCADE,
    spec_weight DOUBLE PRECISION,
    spec_wattage DOUBLE PRECISION,
    spec_form_factor TEXT,
    spec_efficiency_rating TEXT,
    spec_cybernetics_efficiency_rating TEXT,
    spec_cybernetics_noise_rating TEXT,
    spec_modular TEXT,
    spec_color JSONB,
    spec_lighting JSONB,
    spec_length DOUBLE PRECISION,
    spec_fanless BOOLEAN,
    spec_connectors JSONB
);
INSERT INTO psu_components(id) SELECT id FROM components WHERE category = 'PSU';
CREATE INDEX idx_psu_components_form_factor ON psu_components(spec_form_factor);
CREATE INDEX idx_psu_components_wattage ON psu_components(spec_wattage);
CREATE INDEX idx_psu_components_efficiency_rating ON psu_components(spec_efficiency_rating);
CREATE TABLE case_components (
    id UUID PRIMARY KEY REFERENCES components(id) ON DELETE CASCADE,
    spec_form_factor TEXT,
    spec_supported_motherboard_form_factors JSONB,
    spec_color JSONB,
    spec_lighting JSONB,
    spec_power_supply TEXT,
    spec_power_supply_included BOOLEAN,
    spec_supported_power_supply_form_factors JSONB,
    spec_side_panel TEXT,
    spec_has_transparent_side_panel BOOLEAN,
    spec_front_panel_usb TEXT,
    spec_front_usb_ports JSONB,
    spec_max_video_card_length DOUBLE PRECISION,
    spec_max_cpu_cooler_height DOUBLE PRECISION,
    spec_max_psu_length DOUBLE PRECISION,
    spec_internal_3_5_bays DOUBLE PRECISION,
    spec_internal_2_5_bays DOUBLE PRECISION,
    spec_external_3_5_bays DOUBLE PRECISION,
    spec_external_5_25_bays DOUBLE PRECISION,
    spec_power_supply_shroud BOOLEAN,
    spec_expansion_slots DOUBLE PRECISION,
    spec_riser_expansion_slots DOUBLE PRECISION,
    spec_supports_rear_connecting_motherboard BOOLEAN,
    spec_dimensions TEXT,
    spec_dimensions_mm JSONB,
    spec_volume DOUBLE PRECISION,
    spec_weight DOUBLE PRECISION
);
INSERT INTO case_components(id) SELECT id FROM components WHERE category = 'CASE';
CREATE INDEX idx_case_components_form_factor ON case_components(spec_form_factor);
CREATE TABLE cooler_components (
    id UUID PRIMARY KEY REFERENCES components(id) ON DELETE CASCADE,
    spec_weight DOUBLE PRECISION,
    spec_min_fan_rpm DOUBLE PRECISION,
    spec_max_fan_rpm DOUBLE PRECISION,
    spec_min_noise_level DOUBLE PRECISION,
    spec_max_noise_level DOUBLE PRECISION,
    spec_color JSONB,
    spec_lighting JSONB,
    spec_height DOUBLE PRECISION,
    spec_cpu_sockets JSONB,
    spec_water_cooled BOOLEAN,
    spec_radiator_size DOUBLE PRECISION,
    spec_fanless BOOLEAN,
    spec_fan_size DOUBLE PRECISION,
    spec_fan_quantity DOUBLE PRECISION
);
INSERT INTO cooler_components(id) SELECT id FROM components WHERE category = 'COOLER';
CREATE INDEX idx_cooler_components_water_cooled ON cooler_components(spec_water_cooled);
