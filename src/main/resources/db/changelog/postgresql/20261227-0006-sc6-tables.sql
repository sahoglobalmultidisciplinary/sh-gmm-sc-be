-- liquibase formatted sql
-- changeset hoannv:sc6-tables
-- preconditions onFail:WARN onError:HALT


-- distribution_channels
CREATE TABLE IF NOT EXISTS distribution_channels
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    channel_type                 VARCHAR(100),
    description                  TEXT,
    region                       VARCHAR(255),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- distributors
CREATE TABLE IF NOT EXISTS distributors
(
    id                           VARCHAR(36) PRIMARY KEY,
    channel_id                   VARCHAR(36),
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    address                      TEXT,
    city                         VARCHAR(100),
    country                      VARCHAR(100),
    phone                        VARCHAR(20),
    email                        VARCHAR(255),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- distribution_plans
CREATE TABLE IF NOT EXISTS distribution_plans
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    channel_id                   VARCHAR(36),
    period_start                 DATE,
    period_end                   DATE,
    plan_type                    VARCHAR(50),
    status                       VARCHAR(50),
    total_orders                 INTEGER,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- distribution_plan_items
CREATE TABLE IF NOT EXISTS distribution_plan_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    plan_id                      VARCHAR(36),
    distributor_id               VARCHAR(36),
    planned_quantity             NUMERIC(18,3),
    actual_quantity              NUMERIC(18,3),
    planned_delivery_date        DATE,
    region                       VARCHAR(255),
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- dispatch_orders
CREATE TABLE IF NOT EXISTS dispatch_orders
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    plan_item_id                 VARCHAR(36),
    distributor_id               VARCHAR(36),
    dispatch_date                TIMESTAMP WITH TIME ZONE,
    expected_delivery            TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- dispatch_order_items
CREATE TABLE IF NOT EXISTS dispatch_order_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    dispatch_order_id            VARCHAR(36),
    quantity                     NUMERIC(18,3),
    weight_kg                    NUMERIC(10,3),
    lot_number                   VARCHAR(100),
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- dispatch_tracking_logs
CREATE TABLE IF NOT EXISTS dispatch_tracking_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    dispatch_order_id            VARCHAR(36),
    status                       VARCHAR(50),
    location                     TEXT,
    latitude                     NUMERIC(10,7),
    longitude                    NUMERIC(10,7),
    notes                        TEXT,
    logged_by                    VARCHAR(255),
    logged_at                    TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- channel_performance_records
CREATE TABLE IF NOT EXISTS channel_performance_records
(
    id                           VARCHAR(36) PRIMARY KEY,
    channel_id                   VARCHAR(36),
    record_date                  DATE,
    period_start                 DATE,
    period_end                   DATE,
    total_sales                  NUMERIC(18,2),
    total_cost                   NUMERIC(18,2),
    profit_margin                NUMERIC(5,2),
    on_time_delivery_rate        NUMERIC(5,2),
    stock_turnover_rate          NUMERIC(10,4),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- channel_performance_reports
CREATE TABLE IF NOT EXISTS channel_performance_reports
(
    id                           VARCHAR(36) PRIMARY KEY,
    channel_id                   VARCHAR(36),
    report_date                  DATE,
    period_start                 DATE,
    period_end                   DATE,
    strengths                    TEXT,
    weaknesses                   TEXT,
    recommendations              TEXT,
    cost_benefit_analysis        TEXT,
    demand_forecast_notes        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- distribution_scenarios
CREATE TABLE IF NOT EXISTS distribution_scenarios
(
    id                           VARCHAR(36) PRIMARY KEY,
    scenario_name                VARCHAR(255),
    channel_id                   VARCHAR(36),
    scenario_type                VARCHAR(100),
    description                  TEXT,
    parameters                   JSONB,
    expected_impact              TEXT,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- delivery_records
CREATE TABLE IF NOT EXISTS delivery_records
(
    id                           VARCHAR(36) PRIMARY KEY,
    dispatch_order_id            VARCHAR(36),
    distributor_id               VARCHAR(36),
    delivery_date                TIMESTAMP WITH TIME ZONE,
    scheduled_delivery           TIMESTAMP WITH TIME ZONE,
    recipient_name               VARCHAR(255),
    recipient_signature          TEXT,
    delivery_proof_url           TEXT,
    is_on_time                   BOOLEAN,
    delay_minutes                INTEGER,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- delivery_delay_logs
CREATE TABLE IF NOT EXISTS delivery_delay_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    delivery_record_id           VARCHAR(36),
    delay_minutes                INTEGER,
    delay_reason                 TEXT,
    root_cause                   VARCHAR(100),
    recorded_by                  VARCHAR(255),
    recorded_at                  TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- customer_delivery_feedback
CREATE TABLE IF NOT EXISTS customer_delivery_feedback
(
    id                           VARCHAR(36) PRIMARY KEY,
    delivery_record_id           VARCHAR(36),
    rating                       SMALLINT,
    delivery_time_rating         SMALLINT,
    quality_rating               SMALLINT,
    comments                     TEXT,
    channel                      VARCHAR(50),
    submitted_at                 TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
