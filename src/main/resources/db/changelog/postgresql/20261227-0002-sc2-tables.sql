-- liquibase formatted sql
-- changeset hoannv:sc2-tables
-- preconditions onFail:WARN onError:HALT


-- suppliers
CREATE TABLE IF NOT EXISTS suppliers
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    tax_code                     VARCHAR(100),
    address                      TEXT,
    city                         VARCHAR(100),
    country                      VARCHAR(100),
    industry                     VARCHAR(255),
    priority_level               VARCHAR(20),
    website                      VARCHAR(500),
    notes                        TEXT,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supplier_contacts
CREATE TABLE IF NOT EXISTS supplier_contacts
(
    id                           VARCHAR(36) PRIMARY KEY,
    supplier_id                  VARCHAR(36),
    name                         VARCHAR(255),
    position                     VARCHAR(255),
    phone                        VARCHAR(20),
    email                        VARCHAR(255),
    is_primary                   BOOLEAN,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supplier_categories
CREATE TABLE IF NOT EXISTS supplier_categories
(
    id                           VARCHAR(36) PRIMARY KEY,
    name                         VARCHAR(255),
    description                  TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supplier_category_mappings
CREATE TABLE IF NOT EXISTS supplier_category_mappings
(
    id                           VARCHAR(36) PRIMARY KEY,
    supplier_id                  VARCHAR(36),
    category_id                  VARCHAR(36),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supplier_performance_evaluations
CREATE TABLE IF NOT EXISTS supplier_performance_evaluations
(
    id                           VARCHAR(36) PRIMARY KEY,
    supplier_id                  VARCHAR(36),
    evaluation_date              DATE,
    period_start                 DATE,
    period_end                   DATE,
    delivery_time_score          NUMERIC(5,2),
    quality_score                NUMERIC(5,2),
    complaint_rate               NUMERIC(5,2),
    overall_score                NUMERIC(5,2),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supplier_feedback
CREATE TABLE IF NOT EXISTS supplier_feedback
(
    id                           VARCHAR(36) PRIMARY KEY,
    supplier_id                  VARCHAR(36),
    evaluation_id                VARCHAR(36),
    feedback_type                VARCHAR(50),
    content                      TEXT,
    sent_at                      TIMESTAMP WITH TIME ZONE,
    response                     TEXT,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supplier_contracts
CREATE TABLE IF NOT EXISTS supplier_contracts
(
    id                           VARCHAR(36) PRIMARY KEY,
    supplier_id                  VARCHAR(36),
    contract_number              VARCHAR(100),
    title                        VARCHAR(255),
    contract_type                VARCHAR(100),
    start_date                   DATE,
    end_date                     DATE,
    value                        NUMERIC(18,2),
    status                       VARCHAR(50),
    auto_reminder_days           INTEGER,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- contract_approval_steps
CREATE TABLE IF NOT EXISTS contract_approval_steps
(
    id                           VARCHAR(36) PRIMARY KEY,
    contract_id                  VARCHAR(36),
    step_order                   SMALLINT,
    approver_name                VARCHAR(255),
    status                       VARCHAR(50),
    approved_at                  TIMESTAMP WITH TIME ZONE,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- contract_documents
CREATE TABLE IF NOT EXISTS contract_documents
(
    id                           VARCHAR(36) PRIMARY KEY,
    contract_id                  VARCHAR(36),
    document_type                VARCHAR(100),
    file_name                    VARCHAR(255),
    file_path                    TEXT,
    uploaded_at                  TIMESTAMP WITH TIME ZONE,
    is_signed                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- purchase_requests
CREATE TABLE IF NOT EXISTS purchase_requests
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    request_date                 DATE,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- purchase_request_items
CREATE TABLE IF NOT EXISTS purchase_request_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    request_id                   VARCHAR(36),
    quantity                     NUMERIC(18,3),
    unit                         VARCHAR(50),
    estimated_price              NUMERIC(18,2),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- quotations
CREATE TABLE IF NOT EXISTS quotations
(
    id                           VARCHAR(36) PRIMARY KEY,
    supplier_id                  VARCHAR(36),
    request_id                   VARCHAR(36),
    quotation_date               DATE,
    valid_until                  DATE,
    currency                     VARCHAR(10),
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- quotation_items
CREATE TABLE IF NOT EXISTS quotation_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    quotation_id                 VARCHAR(36),
    quantity                     NUMERIC(18,3),
    unit_price                   NUMERIC(18,2),
    discount                     NUMERIC(5,2),
    tax_rate                     NUMERIC(5,2),
    amount                       NUMERIC(18,2),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- purchase_orders
CREATE TABLE IF NOT EXISTS purchase_orders
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    supplier_id                  VARCHAR(36),
    quotation_id                 VARCHAR(36),
    contract_id                  VARCHAR(36),
    currency                     VARCHAR(10),
    exchange_rate                NUMERIC(18,6),
    total_amount                 NUMERIC(18,2),
    status                       VARCHAR(50),
    payment_terms                VARCHAR(255),
    delivery_date                DATE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- purchase_order_items
CREATE TABLE IF NOT EXISTS purchase_order_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    po_id                        VARCHAR(36),
    quantity                     NUMERIC(18,3),
    unit_price                   NUMERIC(18,2),
    discount                     NUMERIC(5,2),
    tax_rate                     NUMERIC(5,2),
    amount                       NUMERIC(18,2),
    delivered_qty                NUMERIC(18,3),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- po_delivery_tracking
CREATE TABLE IF NOT EXISTS po_delivery_tracking
(
    id                           VARCHAR(36) PRIMARY KEY,
    po_id                        VARCHAR(36),
    expected_date                DATE,
    actual_date                  DATE,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- po_payment_schedules
CREATE TABLE IF NOT EXISTS po_payment_schedules
(
    id                           VARCHAR(36) PRIMARY KEY,
    po_id                        VARCHAR(36),
    due_date                     DATE,
    amount                       NUMERIC(18,2),
    status                       VARCHAR(50),
    paid_date                    DATE,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- po_approval_history
CREATE TABLE IF NOT EXISTS po_approval_history
(
    id                           VARCHAR(36) PRIMARY KEY,
    po_id                        VARCHAR(36),
    step_order                   SMALLINT,
    action                       VARCHAR(50),
    action_at                    TIMESTAMP WITH TIME ZONE,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- supplier_price_records
CREATE TABLE IF NOT EXISTS supplier_price_records
(
    id                           VARCHAR(36) PRIMARY KEY,
    supplier_id                  VARCHAR(36),
    effective_date               DATE,
    expiry_date                  DATE,
    unit_price                   NUMERIC(18,2),
    currency                     VARCHAR(10),
    price_threshold              NUMERIC(18,2),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- price_negotiations
CREATE TABLE IF NOT EXISTS price_negotiations
(
    id                           VARCHAR(36) PRIMARY KEY,
    supplier_id                  VARCHAR(36),
    negotiation_date             DATE,
    initial_price                NUMERIC(18,2),
    final_price                  NUMERIC(18,2),
    outcome                      VARCHAR(50),
    reason_for_change            TEXT,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- price_comparison_reports
CREATE TABLE IF NOT EXISTS price_comparison_reports
(
    id                           VARCHAR(36) PRIMARY KEY,
    report_date                  DATE,
    period_start                 DATE,
    period_end                   DATE,
    min_price                    NUMERIC(18,2),
    max_price                    NUMERIC(18,2),
    avg_price                    NUMERIC(18,2),
    best_supplier_id             VARCHAR(36),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
