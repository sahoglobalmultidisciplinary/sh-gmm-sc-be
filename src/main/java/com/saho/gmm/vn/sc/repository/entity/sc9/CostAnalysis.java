package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "cost_analyses")
@Getter
@Setter
public class CostAnalysis extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "analysis_code", length = 100)
    private String analysisCode;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "cost_category", length = 100)
    private String costCategory;

    @Column(name = "segment", length = 255)
    private String segment;

    @Column(name = "total_cost", precision = 18, scale = 2)
    private BigDecimal totalCost;

    @Column(name = "fixed_cost", precision = 18, scale = 2)
    private BigDecimal fixedCost;

    @Column(name = "variable_cost", precision = 18, scale = 2)
    private BigDecimal variableCost;

    @Column(name = "gross_margin_rate", precision = 5, scale = 2)
    private BigDecimal grossMarginRate;

    @Column(name = "analyzed_by", length = 255)
    private String analyzedBy;
}
