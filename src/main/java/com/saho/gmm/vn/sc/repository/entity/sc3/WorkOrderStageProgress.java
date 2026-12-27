package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "work_order_stage_progress")
@Getter
@Setter
public class WorkOrderStageProgress extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "work_order_id", length = 36)
    private String workOrderId;

    @Column(name = "stage_id", length = 36)
    private String stageId;

    @Column(name = "machine_id", length = 36)
    private String machineId;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "planned_start")
    private OffsetDateTime plannedStart;

    @Column(name = "planned_end")
    private OffsetDateTime plannedEnd;

    @Column(name = "actual_start")
    private OffsetDateTime actualStart;

    @Column(name = "actual_end")
    private OffsetDateTime actualEnd;

    @Column(name = "output_quantity", precision = 18, scale = 3)
    private BigDecimal outputQuantity;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
