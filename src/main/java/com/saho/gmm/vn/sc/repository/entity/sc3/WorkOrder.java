package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "work_orders")
@Getter
@Setter
public class WorkOrder extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "production_plan_item_id", length = 36)
    private String productionPlanItemId;

    @Column(name = "target_quantity", precision = 18, scale = 3)
    private BigDecimal targetQuantity;

    @Column(name = "actual_quantity", precision = 18, scale = 3)
    private BigDecimal actualQuantity;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "priority")
    private Short priority;

    @Column(name = "scheduled_start")
    private OffsetDateTime scheduledStart;

    @Column(name = "scheduled_end")
    private OffsetDateTime scheduledEnd;

    @Column(name = "actual_start")
    private OffsetDateTime actualStart;

    @Column(name = "actual_end")
    private OffsetDateTime actualEnd;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
