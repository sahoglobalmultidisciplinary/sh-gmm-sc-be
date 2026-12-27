-- liquibase formatted sql
-- changeset hoannv:sc1-tables
-- preconditions onFail:WARN onError:HALT


-- customers
CREATE TABLE IF NOT EXISTS customers
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    email                        VARCHAR(255),
    phone                        VARCHAR(20),
    address                      TEXT,
    city                         VARCHAR(100),
    country                      VARCHAR(100),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- product_categories
CREATE TABLE IF NOT EXISTS product_categories
(
    id                           VARCHAR(36) PRIMARY KEY,
    parent_id                    VARCHAR(36),
    name                         VARCHAR(255),
    description                  TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- products
CREATE TABLE IF NOT EXISTS products
(
    id                           VARCHAR(36) PRIMARY KEY,
    category_id                  VARCHAR(36),
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    unit                         VARCHAR(50),
    description                  TEXT,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- transactions
CREATE TABLE IF NOT EXISTS transactions
(
    id                           VARCHAR(36) PRIMARY KEY,
    customer_id                  VARCHAR(36),
    transaction_date             TIMESTAMP WITH TIME ZONE,
    total_amount                 NUMERIC(18,2),
    status                       VARCHAR(50),
    channel                      VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- transaction_items
CREATE TABLE IF NOT EXISTS transaction_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    transaction_id               VARCHAR(36),
    product_id                   VARCHAR(36),
    quantity                     NUMERIC(12,3),
    unit_price                   NUMERIC(18,2),
    amount                       NUMERIC(18,2),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- customer_behavior_logs
CREATE TABLE IF NOT EXISTS customer_behavior_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    customer_id                  VARCHAR(36),
    product_id                   VARCHAR(36),
    behavior_type                VARCHAR(50),
    recorded_at                  TIMESTAMP WITH TIME ZONE,
    channel                      VARCHAR(50),
    metadata                     JSONB,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- market_data_sources
CREATE TABLE IF NOT EXISTS market_data_sources
(
    id                           VARCHAR(36) PRIMARY KEY,
    name                         VARCHAR(255),
    source_type                  VARCHAR(50),
    description                  TEXT,
    url                          TEXT,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- market_data_records
CREATE TABLE IF NOT EXISTS market_data_records
(
    id                           VARCHAR(36) PRIMARY KEY,
    source_id                    VARCHAR(36),
    product_id                   VARCHAR(36),
    recorded_date                DATE,
    data_type                    VARCHAR(100),
    value                        NUMERIC(18,4),
    metadata                     JSONB,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- forecast_models
CREATE TABLE IF NOT EXISTS forecast_models
(
    id                           VARCHAR(36) PRIMARY KEY,
    name                         VARCHAR(255),
    model_type                   VARCHAR(100),
    description                  TEXT,
    parameters                   JSONB,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- demand_forecasts
CREATE TABLE IF NOT EXISTS demand_forecasts
(
    id                           VARCHAR(36) PRIMARY KEY,
    product_id                   VARCHAR(36),
    forecast_model_id            VARCHAR(36),
    period_start                 DATE,
    period_end                   DATE,
    forecasted_quantity          NUMERIC(18,3),
    confidence_level             NUMERIC(5,2),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- forecast_evaluations
CREATE TABLE IF NOT EXISTS forecast_evaluations
(
    id                           VARCHAR(36) PRIMARY KEY,
    demand_forecast_id           VARCHAR(36),
    evaluation_date              DATE,
    actual_quantity              NUMERIC(18,3),
    forecasted_quantity          NUMERIC(18,3),
    accuracy_rate                NUMERIC(5,2),
    deviation                    NUMERIC(18,3),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- warehouses
CREATE TABLE IF NOT EXISTS warehouses
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    location                     TEXT,
    capacity                     NUMERIC(18,3),
    warehouse_type               VARCHAR(100),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- inventory
CREATE TABLE IF NOT EXISTS inventory
(
    id                           VARCHAR(36) PRIMARY KEY,
    product_id                   VARCHAR(36),
    warehouse_id                 VARCHAR(36),
    quantity                     NUMERIC(18,3),
    min_level                    NUMERIC(18,3),
    max_level                    NUMERIC(18,3),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- inventory_transactions
CREATE TABLE IF NOT EXISTS inventory_transactions
(
    id                           VARCHAR(36) PRIMARY KEY,
    product_id                   VARCHAR(36),
    warehouse_id                 VARCHAR(36),
    transaction_type             VARCHAR(20),
    quantity                     NUMERIC(18,3),
    transaction_date             TIMESTAMP WITH TIME ZONE,
    reference_id                 VARCHAR(36),
    reference_type               VARCHAR(100),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- resources
CREATE TABLE IF NOT EXISTS resources
(
    id                           VARCHAR(36) PRIMARY KEY,
    name                         VARCHAR(255),
    resource_type                VARCHAR(100),
    capacity                     NUMERIC(18,3),
    unit                         VARCHAR(50),
    cost_per_unit                NUMERIC(18,2),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supply_plans
CREATE TABLE IF NOT EXISTS supply_plans
(
    id                           VARCHAR(36) PRIMARY KEY,
    name                         VARCHAR(255),
    period_start                 DATE,
    period_end                   DATE,
    status                       VARCHAR(50),
    budget                       NUMERIC(18,2),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supply_plan_items
CREATE TABLE IF NOT EXISTS supply_plan_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    supply_plan_id               VARCHAR(36),
    product_id                   VARCHAR(36),
    demand_forecast_id           VARCHAR(36),
    planned_quantity             NUMERIC(18,3),
    actual_quantity              NUMERIC(18,3),
    delivery_date                DATE,
    unit_cost                    NUMERIC(18,2),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supply_plan_resources
CREATE TABLE IF NOT EXISTS supply_plan_resources
(
    id                           VARCHAR(36) PRIMARY KEY,
    supply_plan_id               VARCHAR(36),
    resource_id                  VARCHAR(36),
    allocated_amount             NUMERIC(18,3),
    budget_amount                NUMERIC(18,2),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- production_distribution_plans
CREATE TABLE IF NOT EXISTS production_distribution_plans
(
    id                           VARCHAR(36) PRIMARY KEY,
    supply_plan_id               VARCHAR(36),
    product_id                   VARCHAR(36),
    plan_type                    VARCHAR(50),
    quantity                     NUMERIC(18,3),
    planned_date                 DATE,
    actual_date                  DATE,
    warehouse_id                 VARCHAR(36),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supply_plan_evaluations
CREATE TABLE IF NOT EXISTS supply_plan_evaluations
(
    id                           VARCHAR(36) PRIMARY KEY,
    supply_plan_id               VARCHAR(36),
    evaluation_date              DATE,
    performance_score            NUMERIC(5,2),
    on_time_delivery_rate        NUMERIC(5,2),
    inventory_accuracy           NUMERIC(5,2),
    cost_efficiency              NUMERIC(5,2),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- market_trends
CREATE TABLE IF NOT EXISTS market_trends
(
    id                           VARCHAR(36) PRIMARY KEY,
    name                         VARCHAR(255),
    trend_type                   VARCHAR(100),
    period_start                 DATE,
    period_end                   DATE,
    description                  TEXT,
    impact_level                 VARCHAR(20),
    data_source_id               VARCHAR(36),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- seasonal_factors
CREATE TABLE IF NOT EXISTS seasonal_factors
(
    id                           VARCHAR(36) PRIMARY KEY,
    product_id                   VARCHAR(36),
    season_name                  VARCHAR(100),
    month_start                  SMALLINT,
    month_end                    SMALLINT,
    demand_multiplier            NUMERIC(6,4),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- trend_analyses
CREATE TABLE IF NOT EXISTS trend_analyses
(
    id                           VARCHAR(36) PRIMARY KEY,
    analysis_date                DATE,
    analysis_type                VARCHAR(100),
    period_start                 DATE,
    period_end                   DATE,
    product_id                   VARCHAR(36),
    market_trend_id              VARCHAR(36),
    findings                     TEXT,
    forecast_accuracy            NUMERIC(5,2),
    recommendations              TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
