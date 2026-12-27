-- liquibase formatted sql
-- changeset hoannv:sc3-tables
-- preconditions onFail:WARN onError:HALT


-- machines
CREATE TABLE IF NOT EXISTS machines
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    machine_type                 VARCHAR(100),
    manufacturer                 VARCHAR(255),
    model_number                 VARCHAR(100),
    purchase_date                DATE,
    capacity                     NUMERIC(18,3),
    capacity_unit                VARCHAR(50),
    status                       VARCHAR(50),
    location                     VARCHAR(255),
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- production_stages
CREATE TABLE IF NOT EXISTS production_stages
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    sequence                     SMALLINT,
    description                  TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- production_plans
CREATE TABLE IF NOT EXISTS production_plans
(
    id                           VARCHAR(36) PRIMARY KEY,
    name                         VARCHAR(255),
    plan_type                    VARCHAR(50),
    period_start                 DATE,
    period_end                   DATE,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- production_plan_items
CREATE TABLE IF NOT EXISTS production_plan_items
(
    id                           VARCHAR(36) PRIMARY KEY,
    production_plan_id           VARCHAR(36),
    target_quantity              NUMERIC(18,3),
    actual_quantity              NUMERIC(18,3),
    machine_id                   VARCHAR(36),
    scheduled_start              TIMESTAMP WITH TIME ZONE,
    scheduled_end                TIMESTAMP WITH TIME ZONE,
    priority                     SMALLINT,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- production_capacity_analyses
CREATE TABLE IF NOT EXISTS production_capacity_analyses
(
    id                           VARCHAR(36) PRIMARY KEY,
    analysis_date                DATE,
    machine_id                   VARCHAR(36),
    period_start                 DATE,
    period_end                   DATE,
    available_capacity           NUMERIC(18,3),
    used_capacity                NUMERIC(18,3),
    utilization_rate             NUMERIC(5,2),
    bottleneck_flag              BOOLEAN,
    bottleneck_detail            TEXT,
    suggestion                   TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- work_orders
CREATE TABLE IF NOT EXISTS work_orders
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    production_plan_item_id      VARCHAR(36),
    target_quantity              NUMERIC(18,3),
    actual_quantity              NUMERIC(18,3),
    status                       VARCHAR(50),
    priority                     SMALLINT,
    scheduled_start              TIMESTAMP WITH TIME ZONE,
    scheduled_end                TIMESTAMP WITH TIME ZONE,
    actual_start                 TIMESTAMP WITH TIME ZONE,
    actual_end                   TIMESTAMP WITH TIME ZONE,
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- work_order_stage_progress
CREATE TABLE IF NOT EXISTS work_order_stage_progress
(
    id                           VARCHAR(36) PRIMARY KEY,
    work_order_id                VARCHAR(36),
    stage_id                     VARCHAR(36),
    machine_id                   VARCHAR(36),
    status                       VARCHAR(50),
    planned_start                TIMESTAMP WITH TIME ZONE,
    planned_end                  TIMESTAMP WITH TIME ZONE,
    actual_start                 TIMESTAMP WITH TIME ZONE,
    actual_end                   TIMESTAMP WITH TIME ZONE,
    output_quantity              NUMERIC(18,3),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- production_incidents
CREATE TABLE IF NOT EXISTS production_incidents
(
    id                           VARCHAR(36) PRIMARY KEY,
    work_order_id                VARCHAR(36),
    machine_id                   VARCHAR(36),
    stage_id                     VARCHAR(36),
    incident_type                VARCHAR(100),
    severity                     VARCHAR(20),
    description                  TEXT,
    reported_at                  TIMESTAMP WITH TIME ZONE,
    resolved_at                  TIMESTAMP WITH TIME ZONE,
    root_cause                   TEXT,
    resolution                   TEXT,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- incident_assignments
CREATE TABLE IF NOT EXISTS incident_assignments
(
    id                           VARCHAR(36) PRIMARY KEY,
    incident_id                  VARCHAR(36),
    assigned_at                  TIMESTAMP WITH TIME ZONE,
    resolved_at                  TIMESTAMP WITH TIME ZONE,
    resolution_notes             TEXT,
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- raw_materials
CREATE TABLE IF NOT EXISTS raw_materials
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    unit                         VARCHAR(50),
    category                     VARCHAR(100),
    quality_grade                VARCHAR(50),
    shelf_life_days              INTEGER,
    min_stock_level              NUMERIC(18,3),
    notes                        TEXT,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- raw_material_stock
CREATE TABLE IF NOT EXISTS raw_material_stock
(
    id                           VARCHAR(36) PRIMARY KEY,
    raw_material_id              VARCHAR(36),
    quantity                     NUMERIC(18,3),
    quality_grade                VARCHAR(50),
    received_date                DATE,
    expiry_date                  DATE,
    batch_number                 VARCHAR(100),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- raw_material_orders
CREATE TABLE IF NOT EXISTS raw_material_orders
(
    id                           VARCHAR(36) PRIMARY KEY,
    raw_material_id              VARCHAR(36),
    quantity                     NUMERIC(18,3),
    unit_price                   NUMERIC(18,2),
    order_date                   DATE,
    expected_delivery            DATE,
    actual_delivery              DATE,
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- machine_maintenance_schedules
CREATE TABLE IF NOT EXISTS machine_maintenance_schedules
(
    id                           VARCHAR(36) PRIMARY KEY,
    machine_id                   VARCHAR(36),
    maintenance_type             VARCHAR(100),
    scheduled_date               DATE,
    completed_date               DATE,
    downtime_hours               NUMERIC(6,2),
    cost                         NUMERIC(18,2),
    status                       VARCHAR(50),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- machine_performance_logs
CREATE TABLE IF NOT EXISTS machine_performance_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    machine_id                   VARCHAR(36),
    recorded_at                  TIMESTAMP WITH TIME ZONE,
    operating_hours              NUMERIC(6,2),
    downtime_hours               NUMERIC(6,2),
    utilization_rate             NUMERIC(5,2),
    output_count                 NUMERIC(18,3),
    defect_count                 NUMERIC(18,3),
    oee_score                    NUMERIC(5,2),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- departments
CREATE TABLE IF NOT EXISTS departments
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    description                  TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- employees
CREATE TABLE IF NOT EXISTS employees
(
    id                           VARCHAR(36) PRIMARY KEY,
    code                         VARCHAR(100),
    name                         VARCHAR(255),
    department_id                VARCHAR(36),
    position                     VARCHAR(255),
    hire_date                    DATE,
    skills                       JSONB,
    is_active                    BOOLEAN,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- shifts
CREATE TABLE IF NOT EXISTS shifts
(
    id                           VARCHAR(36) PRIMARY KEY,
    name                         VARCHAR(100),
    start_time                   TIME,
    end_time                     TIME,
    description                  TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- employee_shift_assignments
CREATE TABLE IF NOT EXISTS employee_shift_assignments
(
    id                           VARCHAR(36) PRIMARY KEY,
    employee_id                  VARCHAR(36),
    shift_id                     VARCHAR(36),
    work_date                    DATE,
    actual_start                 TIMESTAMP WITH TIME ZONE,
    actual_end                   TIMESTAMP WITH TIME ZONE,
    work_order_id                VARCHAR(36),
    status                       VARCHAR(50),
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- employee_performance_logs
CREATE TABLE IF NOT EXISTS employee_performance_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    employee_id                  VARCHAR(36),
    work_date                    DATE,
    shift_id                     VARCHAR(36),
    hours_worked                 NUMERIC(5,2),
    tasks_completed              INTEGER,
    productivity_score           NUMERIC(5,2),
    quality_score                NUMERIC(5,2),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- material_flow_logs
CREATE TABLE IF NOT EXISTS material_flow_logs
(
    id                           VARCHAR(36) PRIMARY KEY,
    work_order_id                VARCHAR(36),
    raw_material_id              VARCHAR(36),
    from_stage_id                VARCHAR(36),
    to_stage_id                  VARCHAR(36),
    quantity                     NUMERIC(18,3),
    transferred_at               TIMESTAMP WITH TIME ZONE,
    waste_quantity               NUMERIC(18,3),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- production_kpi_reports
CREATE TABLE IF NOT EXISTS production_kpi_reports
(
    id                           VARCHAR(36) PRIMARY KEY,
    report_date                  DATE,
    period_start                 DATE,
    period_end                   DATE,
    report_type                  VARCHAR(50),
    machine_id                   VARCHAR(36),
    department_id                VARCHAR(36),
    labor_productivity           NUMERIC(10,4),
    machine_efficiency           NUMERIC(5,2),
    material_utilization_rate    NUMERIC(5,2),
    on_time_completion_rate      NUMERIC(5,2),
    defect_rate                  NUMERIC(5,2),
    total_production_qty         NUMERIC(18,3),
    total_waste_qty              NUMERIC(18,3),
    notes                        TEXT,
    version                      INTEGER,
    created_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at                   TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
