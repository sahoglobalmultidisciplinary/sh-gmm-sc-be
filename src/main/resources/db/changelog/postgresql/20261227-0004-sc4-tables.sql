-- liquibase formatted sql
-- changeset hoannv:sc4-tables
-- preconditions onFail:WARN onError:HALT


-- warehouse_zones
CREATE TABLE IF NOT EXISTS warehouse_zones
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    zone_type                    VARCHAR(100),
    capacity                     NUMERIC(18,3),
    capacity_unit                VARCHAR(50),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- warehouse_locations
CREATE TABLE IF NOT EXISTS warehouse_locations
(
    id                           VARCHAR(36) PRIMARY KEY,
    zone_id                      VARCHAR(36),
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    aisle                        VARCHAR(50),
    shelf                        VARCHAR(50),
    bin                          VARCHAR(50),
    capacity                     NUMERIC(18,3),
    is_occupied                  BOOLEAN,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- location_inventory
CREATE TABLE IF NOT EXISTS location_inventory
(
    id                           VARCHAR(36) PRIMARY KEY,
    location_id                  VARCHAR(36),
    quantity                     NUMERIC(18,3),
    lot_number                   VARCHAR(100),
    expiry_date                  DATE,
    sort_strategy                VARCHAR(20),
    status                       VARCHAR(50),
    received_at                  TIMESTAMP WITH TIME ZONE,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- goods_receipts
CREATE TABLE IF NOT EXISTS goods_receipts
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    source_type                  VARCHAR(50),
    source_ref_id                VARCHAR(36),
    receipt_date                 TIMESTAMP WITH TIME ZONE,
    received_by                  VARCHAR(255),
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- goods_receipt_items
CREATE TABLE IF NOT EXISTS goods_receipt_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    receipt_id                   VARCHAR(36),
    location_id                  VARCHAR(36),
    expected_qty                 NUMERIC(18,3),
    received_qty                 NUMERIC(18,3),
    lot_number                   VARCHAR(100),
    expiry_date                  DATE,
    status                       VARCHAR(50),
    operator                     VARCHAR(255),
    scan_method                  VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- goods_issues
CREATE TABLE IF NOT EXISTS goods_issues
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    dest_type                    VARCHAR(50),
    dest_ref_id                  VARCHAR(36),
    issue_date                   TIMESTAMP WITH TIME ZONE,
    issued_by                    VARCHAR(255),
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- goods_issue_items
CREATE TABLE IF NOT EXISTS goods_issue_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    issue_id                     VARCHAR(36),
    location_id                  VARCHAR(36),
    requested_qty                NUMERIC(18,3),
    issued_qty                   NUMERIC(18,3),
    lot_number                   VARCHAR(100),
    status                       VARCHAR(50),
    operator                     VARCHAR(255),
    scan_method                  VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- stock_transfers
CREATE TABLE IF NOT EXISTS stock_transfers
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    from_location_id             VARCHAR(36),
    to_location_id               VARCHAR(36),
    transfer_date                TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    initiated_by                 VARCHAR(255),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- stock_transfer_items
CREATE TABLE IF NOT EXISTS stock_transfer_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    transfer_id                  VARCHAR(36),
    quantity                     NUMERIC(18,3),
    lot_number                   VARCHAR(100),
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- stock_alerts
CREATE TABLE IF NOT EXISTS stock_alerts
(
    id                           VARCHAR(36) PRIMARY KEY,
    alert_type                   VARCHAR(50),
    threshold_value              NUMERIC(18,3),
    actual_value                 NUMERIC(18,3),
    triggered_at                 TIMESTAMP WITH TIME ZONE,
    resolved_at                  TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- inventory_audit_sessions
CREATE TABLE IF NOT EXISTS inventory_audit_sessions
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    zone_id                      VARCHAR(36),
    audit_type                   VARCHAR(50),
    scheduled_at                 TIMESTAMP WITH TIME ZONE,
    started_at                   TIMESTAMP WITH TIME ZONE,
    completed_at                 TIMESTAMP WITH TIME ZONE,
    status                       VARCHAR(50),
    conducted_by                 VARCHAR(255),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- inventory_audit_items
CREATE TABLE IF NOT EXISTS inventory_audit_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    audit_session_id             VARCHAR(36),
    location_id                  VARCHAR(36),
    system_qty                   NUMERIC(18,3),
    counted_qty                  NUMERIC(18,3),
    discrepancy                  NUMERIC(18,3),
    lot_number                   VARCHAR(100),
    scan_method                  VARCHAR(50),
    counted_at                   TIMESTAMP WITH TIME ZONE,
    counted_by                   VARCHAR(255),
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- rfid_barcode_scan_logs
CREATE TABLE IF NOT EXISTS rfid_barcode_scan_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    location_id                  VARCHAR(36),
    scan_type                    VARCHAR(50),
    scan_event                   VARCHAR(100),
    barcode_value                VARCHAR(500),
    rfid_tag                     VARCHAR(500),
    device_id                    VARCHAR(255),
    operator                     VARCHAR(255),
    scanned_at                   TIMESTAMP WITH TIME ZONE,
    ref_doc_id                   VARCHAR(36),
    ref_doc_type                 VARCHAR(100),
    metadata                     JSONB,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
