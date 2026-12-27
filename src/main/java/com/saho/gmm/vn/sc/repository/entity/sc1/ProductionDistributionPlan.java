package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "production_distribution_plans")
@Getter
@Setter
public class ProductionDistributionPlan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "supply_plan_id", length = 36)
    private String supplyPlanId;

    @Column(name = "product_id", length = 36)
    private String productId;

    @Column(name = "plan_type", length = 50)
    private String planType;

    @Column(name = "quantity", precision = 18, scale = 3)
    private BigDecimal quantity;

    @Column(name = "planned_date")
    private LocalDate plannedDate;

    @Column(name = "actual_date")
    private LocalDate actualDate;

    @Column(name = "warehouse_id", length = 36)
    private String warehouseId;

    @Column(name = "status", length = 50)
    private String status;
}
