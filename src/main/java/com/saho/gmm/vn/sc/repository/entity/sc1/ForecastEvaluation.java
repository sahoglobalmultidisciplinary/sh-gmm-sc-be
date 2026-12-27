package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "forecast_evaluations")
@Getter
@Setter
public class ForecastEvaluation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "demand_forecast_id", length = 36)
    private String demandForecastId;

    @Column(name = "evaluation_date")
    private LocalDate evaluationDate;

    @Column(name = "actual_quantity", precision = 18, scale = 3)
    private BigDecimal actualQuantity;

    @Column(name = "forecasted_quantity", precision = 18, scale = 3)
    private BigDecimal forecastedQuantity;

    @Column(name = "accuracy_rate", precision = 5, scale = 2)
    private BigDecimal accuracyRate;

    @Column(name = "deviation", precision = 18, scale = 3)
    private BigDecimal deviation;
}
