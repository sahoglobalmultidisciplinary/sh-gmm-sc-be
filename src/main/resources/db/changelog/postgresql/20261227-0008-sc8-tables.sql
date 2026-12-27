-- liquibase formatted sql
-- changeset hoannv:sc8-tables
-- preconditions onFail:WARN onError:HALT


-- partners
CREATE TABLE IF NOT EXISTS partners
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    partner_type                 VARCHAR(100),
    tax_id                       VARCHAR(100),
    registration_no              VARCHAR(100),
    country                      VARCHAR(100),
    address                      TEXT,
    website                      VARCHAR(500),
    risk_level                   VARCHAR(50),
    status                       VARCHAR(50),
    notes                        TEXT,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- partner_contacts
CREATE TABLE IF NOT EXISTS partner_contacts
(
    id                           VARCHAR(36) PRIMARY KEY,
    partner_id                   VARCHAR(36),
    full_name                    VARCHAR(255),
    job_title                    VARCHAR(255),
    department                   VARCHAR(255),
    phone                        VARCHAR(50),
    email                        VARCHAR(255),
    is_primary                   BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- partner_certifications
CREATE TABLE IF NOT EXISTS partner_certifications
(
    id                           VARCHAR(36) PRIMARY KEY,
    partner_id                   VARCHAR(36),
    cert_name                    VARCHAR(255),
    cert_code                    VARCHAR(100),
    issuing_body                 VARCHAR(255),
    issued_date                  DATE,
    expiry_date                  DATE,
    document_url                 TEXT,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- partner_performance_evaluations
CREATE TABLE IF NOT EXISTS partner_performance_evaluations
(
    id                           VARCHAR(36) PRIMARY KEY,
    partner_id                   VARCHAR(36),
    evaluation_period            VARCHAR(50),
    period_start                 DATE,
    period_end                   DATE,
    on_time_delivery_rate        NUMERIC(5,2),
    quality_compliance           NUMERIC(5,2),
    service_level                NUMERIC(5,2),
    cost_competitiveness         NUMERIC(5,2),
    overall_score                NUMERIC(5,2),
    grade                        VARCHAR(10),
    evaluated_by                 VARCHAR(255),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- partner_interaction_logs
CREATE TABLE IF NOT EXISTS partner_interaction_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    partner_id                   VARCHAR(36),
    interaction_type             VARCHAR(100),
    subject                      VARCHAR(255),
    summary                      TEXT,
    recorded_by                  VARCHAR(255),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- collaboration_workspaces
CREATE TABLE IF NOT EXISTS collaboration_workspaces
(
    id                           VARCHAR(36) PRIMARY KEY,
    name                         VARCHAR(255),
    description                  TEXT,
    workspace_type               VARCHAR(100),
    status                       VARCHAR(50),
    created_by                   VARCHAR(255),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- collaboration_workspace_members
CREATE TABLE IF NOT EXISTS collaboration_workspace_members
(
    id                           VARCHAR(36) PRIMARY KEY,
    workspace_id                 VARCHAR(36),
    partner_id                   VARCHAR(36),
    member_name                  VARCHAR(255),
    role                         VARCHAR(100),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- collaboration_tasks
CREATE TABLE IF NOT EXISTS collaboration_tasks
(
    id                           VARCHAR(36) PRIMARY KEY,
    workspace_id                 VARCHAR(36),
    title                        VARCHAR(255),
    description                  TEXT,
    assigned_to                  VARCHAR(255),
    partner_id                   VARCHAR(36),
    priority                     VARCHAR(50),
    status                       VARCHAR(50),
    due_date                     TIMESTAMP WITH TIME ZONE,
    completed_at                 TIMESTAMP WITH TIME ZONE,
    created_by                   VARCHAR(255),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- data_integration_configs
CREATE TABLE IF NOT EXISTS data_integration_configs
(
    id                           VARCHAR(36) PRIMARY KEY,
    partner_id                   VARCHAR(36),
    integration_type             VARCHAR(100),
    direction                    VARCHAR(50),
    endpoint_url                 TEXT,
    api_key_ref                  VARCHAR(255),
    edi_standard                 VARCHAR(50),
    data_scope                   VARCHAR(255),
    sync_interval_minutes        INTEGER,
    is_active                    BOOLEAN,
    last_synced_at               TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- partner_data_sync_logs
CREATE TABLE IF NOT EXISTS partner_data_sync_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    config_id                    VARCHAR(36),
    sync_direction               VARCHAR(50),
    data_type                    VARCHAR(100),
    records_synced               INTEGER,
    records_failed               INTEGER,
    error_details                JSONB,
    synced_at                    TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- shared_documents
CREATE TABLE IF NOT EXISTS shared_documents
(
    id                           VARCHAR(36) PRIMARY KEY,
    partner_id                   VARCHAR(36),
    title                        VARCHAR(255),
    document_type                VARCHAR(100),
    file_url                     TEXT,
    is_confidential              BOOLEAN,
    shared_by                    VARCHAR(255),
    expires_at                   TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- partner_notifications
CREATE TABLE IF NOT EXISTS partner_notifications
(
    id                           VARCHAR(36) PRIMARY KEY,
    partner_id                   VARCHAR(36),
    notification_type            VARCHAR(100),
    channel                      VARCHAR(50),
    subject                      VARCHAR(255),
    content                      TEXT,
    sent_at                      TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
