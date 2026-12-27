-- liquibase formatted sql
-- changeset hoannv:sc10-tables
-- preconditions onFail:WARN onError:HALT


-- risk_data_sources
CREATE TABLE IF NOT EXISTS risk_data_sources
(
    id                           VARCHAR(36) PRIMARY KEY,
    source_code                  VARCHAR(100),
    source_name                  VARCHAR(255),
    source_type                  VARCHAR(100),
    endpoint_url                 TEXT,
    auth_config                  JSONB,
    polling_interval_min         INTEGER,
    last_fetched_at              TIMESTAMP WITH TIME ZONE,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- risk_monitoring_events
CREATE TABLE IF NOT EXISTS risk_monitoring_events
(
    id                           VARCHAR(36) PRIMARY KEY,
    source_id                    VARCHAR(36),
    event_code                   VARCHAR(100),
    event_type                   VARCHAR(100),
    title                        VARCHAR(255),
    description                  TEXT,
    severity                     VARCHAR(50),
    probability                  NUMERIC(5,2),
    affected_region              VARCHAR(255),
    affected_routes              TEXT,
    affected_suppliers           TEXT,
    raw_data                     JSONB,
    detected_at                  TIMESTAMP WITH TIME ZONE,
    expires_at                   TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- risk_alert_rules
CREATE TABLE IF NOT EXISTS risk_alert_rules
(
    id                           VARCHAR(36) PRIMARY KEY,
    rule_code                    VARCHAR(100),
    rule_name                    VARCHAR(255),
    event_type                   VARCHAR(100),
    severity_min                 VARCHAR(50),
    condition_expr               TEXT,
    notify_teams                 TEXT,
    notify_channels              TEXT,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- risk_alert_notifications
CREATE TABLE IF NOT EXISTS risk_alert_notifications
(
    id                           VARCHAR(36) PRIMARY KEY,
    rule_id                      VARCHAR(36),
    event_id                     VARCHAR(36),
    recipient_team               VARCHAR(255),
    channel                      VARCHAR(50),
    message                      TEXT,
    sent_at                      TIMESTAMP WITH TIME ZONE,
    acknowledged_at              TIMESTAMP WITH TIME ZONE,
    acknowledged_by              VARCHAR(255),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- contingency_scenarios
CREATE TABLE IF NOT EXISTS contingency_scenarios
(
    id                           VARCHAR(36) PRIMARY KEY,
    scenario_code                VARCHAR(100),
    scenario_name                VARCHAR(255),
    risk_type                    VARCHAR(100),
    description                  TEXT,
    trigger_conditions           TEXT,
    severity_level               VARCHAR(50),
    required_resources           JSONB,
    is_active                    BOOLEAN,
    last_tested_at               TIMESTAMP WITH TIME ZONE,
    next_test_at                 TIMESTAMP WITH TIME ZONE,
    created_by                   VARCHAR(255),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- contingency_plan_actions
CREATE TABLE IF NOT EXISTS contingency_plan_actions
(
    id                           VARCHAR(36) PRIMARY KEY,
    scenario_id                  VARCHAR(36),
    action_order                 INTEGER,
    action_code                  VARCHAR(100),
    action_name                  VARCHAR(255),
    action_type                  VARCHAR(100),
    responsible_team             VARCHAR(255),
    description                  TEXT,
    estimated_duration_hours     INTEGER,
    auto_trigger                 BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- incident_records
CREATE TABLE IF NOT EXISTS incident_records
(
    id                           VARCHAR(36) PRIMARY KEY,
    incident_code                VARCHAR(100),
    scenario_id                  VARCHAR(36),
    event_id                     VARCHAR(36),
    title                        VARCHAR(255),
    description                  TEXT,
    severity                     VARCHAR(50),
    status                       VARCHAR(50),
    detected_at                  TIMESTAMP WITH TIME ZONE,
    resolved_at                  TIMESTAMP WITH TIME ZONE,
    response_summary             TEXT,
    lessons_learned              TEXT,
    created_by                   VARCHAR(255),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- incident_actions_taken
CREATE TABLE IF NOT EXISTS incident_actions_taken
(
    id                           VARCHAR(36) PRIMARY KEY,
    incident_id                  VARCHAR(36),
    action_id                    VARCHAR(36),
    action_name                  VARCHAR(255),
    performed_by                 VARCHAR(255),
    performed_at                 TIMESTAMP WITH TIME ZONE,
    outcome                      TEXT,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- compliance_regulations
CREATE TABLE IF NOT EXISTS compliance_regulations
(
    id                           VARCHAR(36) PRIMARY KEY,
    regulation_code              VARCHAR(100),
    regulation_name              VARCHAR(255),
    regulation_type              VARCHAR(100),
    issuing_authority            VARCHAR(255),
    country_region               VARCHAR(255),
    effective_date               DATE,
    expiry_date                  DATE,
    description                  TEXT,
    requirements                 TEXT,
    penalty_info                 TEXT,
    document_url                 TEXT,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- compliance_audits
CREATE TABLE IF NOT EXISTS compliance_audits
(
    id                           VARCHAR(36) PRIMARY KEY,
    audit_code                   VARCHAR(100),
    audit_name                   VARCHAR(255),
    audit_type                   VARCHAR(100),
    regulation_ids               VARCHAR(36),
    audited_entity               VARCHAR(255),
    audited_entity_type          VARCHAR(100),
    scheduled_date               DATE,
    completed_date               DATE,
    auditor                      VARCHAR(255),
    overall_result               VARCHAR(50),
    compliance_score             NUMERIC(5,2),
    findings                     TEXT,
    recommendations              TEXT,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- compliance_violations
CREATE TABLE IF NOT EXISTS compliance_violations
(
    id                           VARCHAR(36) PRIMARY KEY,
    audit_id                     VARCHAR(36),
    regulation_id                VARCHAR(36),
    violation_code               VARCHAR(100),
    violation_type               VARCHAR(100),
    severity                     VARCHAR(50),
    description                  TEXT,
    detected_at                  TIMESTAMP WITH TIME ZONE,
    corrective_action            TEXT,
    due_date                     DATE,
    resolved_at                  TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- compliance_reports
CREATE TABLE IF NOT EXISTS compliance_reports
(
    id                           VARCHAR(36) PRIMARY KEY,
    report_code                  VARCHAR(100),
    report_name                  VARCHAR(255),
    regulation_id                VARCHAR(36),
    period_start                 DATE,
    period_end                   DATE,
    submitted_to                 VARCHAR(255),
    submitted_at                 TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    report_data                  JSONB,
    document_url                 TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
