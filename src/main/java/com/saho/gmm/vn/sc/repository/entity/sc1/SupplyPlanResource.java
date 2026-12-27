package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "supply_plan_resources")
@Getter
@Setter
public class SupplyPlanResource extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "supply_plan_id", length = 36)
    private String supplyPlanId;

    @Column(name = "resource_id", length = 36)
    private String resourceId;

    @Column(name = "allocated_amount", precision = 18, scale = 3)
    private BigDecimal allocatedAmount;

    @Column(name = "budget_amount", precision = 18, scale = 2)
    private BigDecimal budgetAmount;
}
