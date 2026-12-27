package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "cost_comparison_reports")
@Getter
@Setter
public class CostComparisonReport extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "report_code", length = 100)
    private String reportCode;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "dimension", length = 100)
    private String dimension;

    @Column(name = "dimension_value", length = 255)
    private String dimensionValue;

    @Column(name = "cost_amount", precision = 18, scale = 2)
    private BigDecimal costAmount;

    @Column(name = "cost_share_pct", precision = 5, scale = 2)
    private BigDecimal costSharePct;

    @Column(name = "variance_pct", precision = 5, scale = 2)
    private BigDecimal variancePct;
}
