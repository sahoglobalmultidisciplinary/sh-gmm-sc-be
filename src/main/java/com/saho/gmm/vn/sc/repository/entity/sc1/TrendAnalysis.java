package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "trend_analyses")
@Getter
@Setter
public class TrendAnalysis extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "analysis_date")
    private LocalDate analysisDate;

    @Column(name = "analysis_type", length = 100)
    private String analysisType;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "product_id", length = 36)
    private String productId;

    @Column(name = "market_trend_id", length = 36)
    private String marketTrendId;

    @Column(name = "findings", columnDefinition = "TEXT")
    private String findings;

    @Column(name = "forecast_accuracy", precision = 5, scale = 2)
    private BigDecimal forecastAccuracy;

    @Column(name = "recommendations", columnDefinition = "TEXT")
    private String recommendations;
}
