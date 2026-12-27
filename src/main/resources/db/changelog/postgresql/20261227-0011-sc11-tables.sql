-- liquibase formatted sql
-- changeset hoannv:sc11-tables
-- preconditions onFail:WARN onError:HALT


-- integration_systems
CREATE TABLE IF NOT EXISTS integration_systems
(
    id                           VARCHAR(36) PRIMARY KEY,
    system_code                  VARCHAR(100),
    system_name                  VARCHAR(255),
    system_type                  VARCHAR(100),
    vendor                       VARCHAR(255),
    base_url                     TEXT,
    auth_type                    VARCHAR(50),
    auth_config                  JSONB,
    data_format                  VARCHAR(50),
    protocol                     VARCHAR(50),
    sync_direction               VARCHAR(50),
    is_active                    BOOLEAN,
    last_connected_at            TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- data_sync_configs
CREATE TABLE IF NOT EXISTS data_sync_configs
(
    id                           VARCHAR(36) PRIMARY KEY,
    system_id                    VARCHAR(36),
    config_code                  VARCHAR(100),
    entity_type                  VARCHAR(100),
    sync_direction               VARCHAR(50),
    schedule_type                VARCHAR(50),
    cron_expression              VARCHAR(100),
    field_mapping                JSONB,
    filter_conditions            JSONB,
    conflict_strategy            VARCHAR(50),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- data_sync_logs
CREATE TABLE IF NOT EXISTS data_sync_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    config_id                    VARCHAR(36),
    system_id                    VARCHAR(36),
    sync_type                    VARCHAR(50),
    entity_type                  VARCHAR(100),
    records_processed            INTEGER,
    records_success              INTEGER,
    records_failed               INTEGER,
    started_at                   TIMESTAMP WITH TIME ZONE,
    completed_at                 TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    error_details                JSONB,
    triggered_by                 VARCHAR(255),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- api_endpoints
CREATE TABLE IF NOT EXISTS api_endpoints
(
    id                           VARCHAR(36) PRIMARY KEY,
    system_id                    VARCHAR(36),
    endpoint_code                VARCHAR(100),
    endpoint_name                VARCHAR(255),
    http_method                  VARCHAR(10),
    path                         TEXT,
    description                  TEXT,
    request_schema               JSONB,
    response_schema              JSONB,
    auth_required                BOOLEAN,
    rate_limit_per_min           INTEGER,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- api_credentials
CREATE TABLE IF NOT EXISTS api_credentials
(
    id                           VARCHAR(36) PRIMARY KEY,
    system_id                    VARCHAR(36),
    credential_name              VARCHAR(255),
    auth_type                    VARCHAR(50),
    client_id                    VARCHAR(255),
    credential_hash              TEXT,
    scopes                       TEXT,
    expires_at                   TIMESTAMP WITH TIME ZONE,
    is_active                    BOOLEAN,
    last_used_at                 TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- api_request_logs
CREATE TABLE IF NOT EXISTS api_request_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    endpoint_id                  VARCHAR(36),
    credential_id                VARCHAR(36),
    system_id                    VARCHAR(36),
    method                       VARCHAR(10),
    path                         TEXT,
    status_code                  INTEGER,
    request_body_size            INTEGER,
    response_body_size           INTEGER,
    duration_ms                  INTEGER,
    ip_address                   VARCHAR(50),
    is_error                     BOOLEAN,
    error_message                TEXT,
    requested_at                 TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- iot_devices
CREATE TABLE IF NOT EXISTS iot_devices
(
    id                           VARCHAR(36) PRIMARY KEY,
    device_code                  VARCHAR(100),
    device_name                  VARCHAR(255),
    device_type                  VARCHAR(100),
    serial_number                VARCHAR(255),
    manufacturer                 VARCHAR(255),
    firmware_version             VARCHAR(50),
    attached_to                  VARCHAR(255),
    attached_to_type             VARCHAR(100),
    location_lat                 NUMERIC(10,7),
    location_lng                 NUMERIC(10,7),
    battery_pct                  NUMERIC(5,2),
    is_active                    BOOLEAN,
    last_seen_at                 TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- iot_threshold_configs
CREATE TABLE IF NOT EXISTS iot_threshold_configs
(
    id                           VARCHAR(36) PRIMARY KEY,
    device_id                    VARCHAR(36),
    metric_type                  VARCHAR(100),
    unit                         VARCHAR(20),
    min_value                    NUMERIC(12,4),
    max_value                    NUMERIC(12,4),
    warning_min                  NUMERIC(12,4),
    warning_max                  NUMERIC(12,4),
    alert_on_breach              BOOLEAN,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- iot_sensor_readings
CREATE TABLE IF NOT EXISTS iot_sensor_readings
(
    id                           VARCHAR(36) PRIMARY KEY,
    device_id                    VARCHAR(36),
    metric_type                  VARCHAR(100),
    value                        NUMERIC(12,4),
    unit                         VARCHAR(20),
    location_lat                 NUMERIC(10,7),
    location_lng                 NUMERIC(10,7),
    recorded_at                  TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- iot_alerts
CREATE TABLE IF NOT EXISTS iot_alerts
(
    id                           VARCHAR(36) PRIMARY KEY,
    device_id                    VARCHAR(36),
    threshold_config_id          VARCHAR(36),
    reading_id                   VARCHAR(36),
    alert_type                   VARCHAR(100),
    metric_type                  VARCHAR(100),
    measured_value               NUMERIC(12,4),
    threshold_value              NUMERIC(12,4),
    severity                     VARCHAR(50),
    message                      TEXT,
    triggered_at                 TIMESTAMP WITH TIME ZONE,
    acknowledged_at              TIMESTAMP WITH TIME ZONE,
    acknowledged_by              VARCHAR(255),
    resolved_at                  TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    auto_action_taken            TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
