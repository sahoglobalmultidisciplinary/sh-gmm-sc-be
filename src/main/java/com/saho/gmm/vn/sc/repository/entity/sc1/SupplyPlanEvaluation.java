package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "supply_plan_evaluations")
@Getter
@Setter
public class SupplyPlanEvaluation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "supply_plan_id", length = 36)
    private String supplyPlanId;

    @Column(name = "evaluation_date")
    private LocalDate evaluationDate;

    @Column(name = "performance_score", precision = 5, scale = 2)
    private BigDecimal performanceScore;

    @Column(name = "on_time_delivery_rate", precision = 5, scale = 2)
    private BigDecimal onTimeDeliveryRate;

    @Column(name = "inventory_accuracy", precision = 5, scale = 2)
    private BigDecimal inventoryAccuracy;

    @Column(name = "cost_efficiency", precision = 5, scale = 2)
    private BigDecimal costEfficiency;
}
