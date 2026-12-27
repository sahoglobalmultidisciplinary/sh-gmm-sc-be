package com.saho.gmm.vn.sc.repository.entity.sc8;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "partner_performance_evaluations")
@Getter
@Setter
public class PartnerPerformanceEvaluation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "partner_id", length = 36)
    private String partnerId;

    @Column(name = "evaluation_period", length = 50)
    private String evaluationPeriod;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "on_time_delivery_rate", precision = 5, scale = 2)
    private BigDecimal onTimeDeliveryRate;

    @Column(name = "quality_compliance", precision = 5, scale = 2)
    private BigDecimal qualityCompliance;

    @Column(name = "service_level", precision = 5, scale = 2)
    private BigDecimal serviceLevel;

    @Column(name = "cost_competitiveness", precision = 5, scale = 2)
    private BigDecimal costCompetitiveness;

    @Column(name = "overall_score", precision = 5, scale = 2)
    private BigDecimal overallScore;

    @Column(name = "grade", length = 10)
    private String grade;

    @Column(name = "evaluated_by", length = 255)
    private String evaluatedBy;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
