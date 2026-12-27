package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "production_plan_items")
@Getter
@Setter
public class ProductionPlanItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "production_plan_id", length = 36)
    private String productionPlanId;

    @Column(name = "target_quantity", precision = 18, scale = 3)
    private BigDecimal targetQuantity;

    @Column(name = "actual_quantity", precision = 18, scale = 3)
    private BigDecimal actualQuantity;

    @Column(name = "machine_id", length = 36)
    private String machineId;

    @Column(name = "scheduled_start")
    private OffsetDateTime scheduledStart;

    @Column(name = "scheduled_end")
    private OffsetDateTime scheduledEnd;

    @Column(name = "priority")
    private Short priority;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
