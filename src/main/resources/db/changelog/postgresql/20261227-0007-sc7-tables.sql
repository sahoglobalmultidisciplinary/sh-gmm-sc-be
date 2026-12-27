-- liquibase formatted sql
-- changeset hoannv:sc7-tables
-- preconditions onFail:WARN onError:HALT


-- sales_channels
CREATE TABLE IF NOT EXISTS sales_channels
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    channel_type                 VARCHAR(100),
    platform_name                VARCHAR(255),
    description                  TEXT,
    region                       VARCHAR(255),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- sales_channel_configs
CREATE TABLE IF NOT EXISTS sales_channel_configs
(
    id                           VARCHAR(36) PRIMARY KEY,
    channel_id                   VARCHAR(36),
    api_endpoint                 TEXT,
    api_key_ref                  VARCHAR(255),
    sync_interval_minutes        INTEGER,
    auto_confirm_orders          BOOLEAN,
    is_active                    BOOLEAN,
    last_synced_at               TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- sales_orders
CREATE TABLE IF NOT EXISTS sales_orders
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    channel_id                   VARCHAR(36),
    customer_id                  VARCHAR(36),
    channel_order_ref            VARCHAR(255),
    order_date                   TIMESTAMP WITH TIME ZONE,
    confirmed_at                 TIMESTAMP WITH TIME ZONE,
    estimated_delivery           TIMESTAMP WITH TIME ZONE,
    actual_delivery              TIMESTAMP WITH TIME ZONE,
    total_amount                 NUMERIC(18,2),
    currency                     VARCHAR(10),
    shipping_address             TEXT,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- sales_order_items
CREATE TABLE IF NOT EXISTS sales_order_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    order_id                     VARCHAR(36),
    product_id                   VARCHAR(36),
    quantity                     NUMERIC(18,3),
    unit_price                   NUMERIC(18,2),
    discount                     NUMERIC(5,2),
    amount                       NUMERIC(18,2),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- order_status_logs
CREATE TABLE IF NOT EXISTS order_status_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    order_id                     VARCHAR(36),
    status                       VARCHAR(50),
    changed_by                   VARCHAR(255),
    notes                        TEXT,
    source                       VARCHAR(100),
    changed_at                   TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- order_notifications
CREATE TABLE IF NOT EXISTS order_notifications
(
    id                           VARCHAR(36) PRIMARY KEY,
    order_id                     VARCHAR(36),
    recipient_type               VARCHAR(50),
    channel                      VARCHAR(50),
    subject                      VARCHAR(255),
    content                      TEXT,
    sent_at                      TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- order_sync_logs
CREATE TABLE IF NOT EXISTS order_sync_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    channel_id                   VARCHAR(36),
    sync_type                    VARCHAR(50),
    records_synced               INTEGER,
    records_failed               INTEGER,
    error_details                JSONB,
    synced_at                    TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- return_requests
CREATE TABLE IF NOT EXISTS return_requests
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    order_id                     VARCHAR(36),
    customer_id                  VARCHAR(36),
    request_date                 TIMESTAMP WITH TIME ZONE,
    reason                       TEXT,
    return_type                  VARCHAR(50),
    total_refund_amount          NUMERIC(18,2),
    status                       VARCHAR(50),
    processed_by                 VARCHAR(255),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- return_request_items
CREATE TABLE IF NOT EXISTS return_request_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    return_request_id            VARCHAR(36),
    order_item_id                VARCHAR(36),
    product_id                   VARCHAR(36),
    quantity                     NUMERIC(18,3),
    reason                       TEXT,
    condition                    VARCHAR(100),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- return_status_logs
CREATE TABLE IF NOT EXISTS return_status_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    return_request_id            VARCHAR(36),
    status                       VARCHAR(50),
    notes                        TEXT,
    changed_by                   VARCHAR(255),
    changed_at                   TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- order_reports
CREATE TABLE IF NOT EXISTS order_reports
(
    id                           VARCHAR(36) PRIMARY KEY,
    report_date                  DATE,
    period_start                 DATE,
    period_end                   DATE,
    channel_id                   VARCHAR(36),
    total_orders                 INTEGER,
    confirmed_orders             INTEGER,
    delivered_orders             INTEGER,
    cancelled_orders             INTEGER,
    returned_orders              INTEGER,
    on_time_delivery_rate        NUMERIC(5,2),
    avg_processing_time_hrs      NUMERIC(8,2),
    total_revenue                NUMERIC(18,2),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
