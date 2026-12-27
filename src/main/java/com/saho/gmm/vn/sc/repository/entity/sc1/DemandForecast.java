package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "demand_forecasts")
@Getter
@Setter
public class DemandForecast extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "product_id", length = 36)
    private String productId;

    @Column(name = "forecast_model_id", length = 36)
    private String forecastModelId;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "forecasted_quantity", precision = 18, scale = 3)
    private BigDecimal forecastedQuantity;

    @Column(name = "confidence_level", precision = 5, scale = 2)
    private BigDecimal confidenceLevel;

    @Column(name = "status", length = 50)
    private String status;
}
