package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "supply_plan_items")
@Getter
@Setter
public class SupplyPlanItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "supply_plan_id", length = 36)
    private String supplyPlanId;

    @Column(name = "product_id", length = 36)
    private String productId;

    @Column(name = "demand_forecast_id", length = 36)
    private String demandForecastId;

    @Column(name = "planned_quantity", precision = 18, scale = 3)
    private BigDecimal plannedQuantity;

    @Column(name = "actual_quantity", precision = 18, scale = 3)
    private BigDecimal actualQuantity;

    @Column(name = "delivery_date")
    private LocalDate deliveryDate;

    @Column(name = "unit_cost", precision = 18, scale = 2)
    private BigDecimal unitCost;

    @Column(name = "status", length = 50)
    private String status;
}
