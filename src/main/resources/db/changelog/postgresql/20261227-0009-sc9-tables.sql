-- liquibase formatted sql
-- changeset hoannv:sc9-tables
-- preconditions onFail:WARN onError:HALT


-- kpi_definitions
CREATE TABLE IF NOT EXISTS kpi_definitions
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    description                  TEXT,
    category                     VARCHAR(100),
    unit                         VARCHAR(50),
    target_value                 NUMERIC(18,4),
    warning_threshold            NUMERIC(18,4),
    critical_threshold           NUMERIC(18,4),
    higher_is_better             BOOLEAN,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- performance_reports
CREATE TABLE IF NOT EXISTS performance_reports
(
    id                           VARCHAR(36) PRIMARY KEY,
    report_code                  VARCHAR(100),
    report_name                  VARCHAR(255),
    report_type                  VARCHAR(100),
    period_start                 DATE,
    period_end                   DATE,
    source_modules               TEXT,
    generated_by                 VARCHAR(255),
    status                       VARCHAR(50),
    summary                      TEXT,
    report_url                   TEXT,
    scheduled                    BOOLEAN,
    next_scheduled_at            TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- performance_report_metrics
CREATE TABLE IF NOT EXISTS performance_report_metrics
(
    id                           VARCHAR(36) PRIMARY KEY,
    report_id                    VARCHAR(36),
    kpi_id                       VARCHAR(36),
    actual_value                 NUMERIC(18,4),
    target_value                 NUMERIC(18,4),
    variance                     NUMERIC(18,4),
    recorded_at                  TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- cost_records
CREATE TABLE IF NOT EXISTS cost_records
(
    id                           VARCHAR(36) PRIMARY KEY,
    cost_date                    DATE,
    cost_category                VARCHAR(100),
    cost_type                    VARCHAR(50),
    amount                       NUMERIC(18,2),
    currency                     VARCHAR(10),
    reference_id                 VARCHAR(36),
    reference_type               VARCHAR(100),
    segment                      VARCHAR(255),
    recorded_by                  VARCHAR(255),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- cost_analyses
CREATE TABLE IF NOT EXISTS cost_analyses
(
    id                           VARCHAR(36) PRIMARY KEY,
    analysis_code                VARCHAR(100),
    period_start                 DATE,
    period_end                   DATE,
    cost_category                VARCHAR(100),
    segment                      VARCHAR(255),
    total_cost                   NUMERIC(18,2),
    fixed_cost                   NUMERIC(18,2),
    variable_cost                NUMERIC(18,2),
    gross_margin_rate            NUMERIC(5,2),
    analyzed_by                  VARCHAR(255),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- cost_comparison_reports
CREATE TABLE IF NOT EXISTS cost_comparison_reports
(
    id                           VARCHAR(36) PRIMARY KEY,
    report_code                  VARCHAR(100),
    period_start                 DATE,
    period_end                   DATE,
    dimension                    VARCHAR(100),
    dimension_value              VARCHAR(255),
    cost_amount                  NUMERIC(18,2),
    cost_share_pct               NUMERIC(5,2),
    variance_pct                 NUMERIC(5,2),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- ai_prediction_models
CREATE TABLE IF NOT EXISTS ai_prediction_models
(
    id                           VARCHAR(36) PRIMARY KEY,
    model_code                   VARCHAR(100),
    model_name                   VARCHAR(255),
    model_type                   VARCHAR(100),
    algorithm                    VARCHAR(100),
    accuracy_score               NUMERIC(5,4),
    training_data_from           DATE,
    training_data_to             DATE,
    is_active                    BOOLEAN,
    last_trained_at              TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- ai_predictions
CREATE TABLE IF NOT EXISTS ai_predictions
(
    id                           VARCHAR(36) PRIMARY KEY,
    model_id                     VARCHAR(36),
    prediction_type              VARCHAR(100),
    target_entity                VARCHAR(255),
    predicted_value              NUMERIC(18,4),
    confidence                   NUMERIC(5,4),
    prediction_for               DATE,
    actual_value                 NUMERIC(18,4),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- risk_alerts
CREATE TABLE IF NOT EXISTS risk_alerts
(
    id                           VARCHAR(36) PRIMARY KEY,
    alert_code                   VARCHAR(100),
    model_id                     VARCHAR(36),
    risk_type                    VARCHAR(100),
    severity                     VARCHAR(50),
    title                        VARCHAR(255),
    affected_entity              VARCHAR(255),
    detected_at                  TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- optimization_recommendations
CREATE TABLE IF NOT EXISTS optimization_recommendations
(
    id                           VARCHAR(36) PRIMARY KEY,
    model_id                     VARCHAR(36),
    recommendation_type          VARCHAR(100),
    title                        VARCHAR(255),
    description                  TEXT,
    estimated_savings            NUMERIC(18,2),
    priority                     VARCHAR(50),
    status                       VARCHAR(50),
    implemented_at               TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- scenario_simulations
CREATE TABLE IF NOT EXISTS scenario_simulations
(
    id                           VARCHAR(36) PRIMARY KEY,
    scenario_name                VARCHAR(255),
    scenario_type                VARCHAR(100),
    description                  TEXT,
    input_parameters             JSONB,
    simulation_result            JSONB,
    outcome_summary              TEXT,
    simulated_by                 VARCHAR(255),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
