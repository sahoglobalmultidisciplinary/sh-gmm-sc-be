-- liquibase formatted sql
-- changeset hoannv:sc5-tables
-- preconditions onFail:WARN onError:HALT


-- carriers
CREATE TABLE IF NOT EXISTS carriers
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    carrier_type                 VARCHAR(50),
    phone                        VARCHAR(20),
    email                        VARCHAR(255),
    website                      VARCHAR(500),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- carrier_api_configs
CREATE TABLE IF NOT EXISTS carrier_api_configs
(
    id                           VARCHAR(36) PRIMARY KEY,
    carrier_id                   VARCHAR(36),
    api_base_url                 TEXT,
    api_key_ref                  VARCHAR(255),
    auth_type                    VARCHAR(50),
    sync_interval_minutes        INTEGER,
    is_active                    BOOLEAN,
    last_synced_at               TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- vehicles
CREATE TABLE IF NOT EXISTS vehicles
(
    id                           VARCHAR(36) PRIMARY KEY,
    carrier_id                   VARCHAR(36),
    plate_number                 VARCHAR(50),
    vehicle_type                 VARCHAR(100),
    brand                        VARCHAR(100),
    model                        VARCHAR(100),
    capacity_weight              NUMERIC(18,3),
    capacity_volume              NUMERIC(18,3),
    fuel_type                    VARCHAR(50),
    gps_device_id                VARCHAR(255),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- drivers
CREATE TABLE IF NOT EXISTS drivers
(
    id                           VARCHAR(36) PRIMARY KEY,
    carrier_id                   VARCHAR(36),
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    phone                        VARCHAR(20),
    license_number               VARCHAR(100),
    license_expiry               DATE,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- delivery_schedules
CREATE TABLE IF NOT EXISTS delivery_schedules
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    carrier_id                   VARCHAR(36),
    vehicle_id                   VARCHAR(36),
    driver_id                    VARCHAR(36),
    scheduled_date               DATE,
    departure_time               TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- delivery_routes
CREATE TABLE IF NOT EXISTS delivery_routes
(
    id                           VARCHAR(36) PRIMARY KEY,
    schedule_id                  VARCHAR(36),
    route_name                   VARCHAR(255),
    origin                       TEXT,
    destination                  TEXT,
    total_distance_km            NUMERIC(10,2),
    estimated_duration_min       INTEGER,
    route_type                   VARCHAR(50),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- delivery_route_stops
CREATE TABLE IF NOT EXISTS delivery_route_stops
(
    id                           VARCHAR(36) PRIMARY KEY,
    route_id                     VARCHAR(36),
    stop_order                   SMALLINT,
    address                      TEXT,
    latitude                     NUMERIC(10,7),
    longitude                    NUMERIC(10,7),
    estimated_arrival            TIMESTAMP WITH TIME ZONE,
    actual_arrival               TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- shipments
CREATE TABLE IF NOT EXISTS shipments
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    schedule_id                  VARCHAR(36),
    carrier_id                   VARCHAR(36),
    shipper_ref_id               VARCHAR(36),
    shipper_ref_type             VARCHAR(100),
    origin                       TEXT,
    destination                  TEXT,
    weight_kg                    NUMERIC(10,3),
    volume_m3                    NUMERIC(10,3),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- shipment_items
CREATE TABLE IF NOT EXISTS shipment_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    shipment_id                  VARCHAR(36),
    quantity                     NUMERIC(18,3),
    weight_kg                    NUMERIC(10,3),
    lot_number                   VARCHAR(100),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- shipment_status_logs
CREATE TABLE IF NOT EXISTS shipment_status_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    shipment_id                  VARCHAR(36),
    status                       VARCHAR(50),
    location                     TEXT,
    latitude                     NUMERIC(10,7),
    longitude                    NUMERIC(10,7),
    notes                        TEXT,
    logged_at                    TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- vehicle_gps_logs
CREATE TABLE IF NOT EXISTS vehicle_gps_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    vehicle_id                   VARCHAR(36),
    schedule_id                  VARCHAR(36),
    latitude                     NUMERIC(10,7),
    longitude                    NUMERIC(10,7),
    speed_kmh                    NUMERIC(6,2),
    heading                      NUMERIC(5,2),
    event_type                   VARCHAR(50),
    logged_at                    TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- vehicle_gps_current
CREATE TABLE IF NOT EXISTS vehicle_gps_current
(
    id                           VARCHAR(36) PRIMARY KEY,
    latitude                     NUMERIC(10,7),
    longitude                    NUMERIC(10,7),
    speed_kmh                    NUMERIC(6,2),
    heading                      NUMERIC(5,2),
    status                       VARCHAR(50),
    last_updated                 TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- delivery_performance_reports
CREATE TABLE IF NOT EXISTS delivery_performance_reports
(
    id                           VARCHAR(36) PRIMARY KEY,
    carrier_id                   VARCHAR(36),
    vehicle_id                   VARCHAR(36),
    driver_id                    VARCHAR(36),
    report_date                  DATE,
    period_start                 DATE,
    period_end                   DATE,
    total_deliveries             INTEGER,
    on_time_count                INTEGER,
    on_time_rate                 NUMERIC(5,2),
    avg_delay_minutes            NUMERIC(8,2),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- carrier_performance_evaluations
CREATE TABLE IF NOT EXISTS carrier_performance_evaluations
(
    id                           VARCHAR(36) PRIMARY KEY,
    carrier_id                   VARCHAR(36),
    evaluation_date              DATE,
    period_start                 DATE,
    period_end                   DATE,
    accuracy_score               NUMERIC(5,2),
    timeliness_score             NUMERIC(5,2),
    fulfillment_rate             NUMERIC(5,2),
    overall_score                NUMERIC(5,2),
    feedback                     TEXT,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
