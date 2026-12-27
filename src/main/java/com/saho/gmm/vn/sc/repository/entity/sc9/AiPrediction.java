package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "ai_predictions")
@Getter
@Setter
public class AiPrediction extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "model_id", length = 36)
    private String modelId;

    @Column(name = "prediction_type", length = 100)
    private String predictionType;

    @Column(name = "target_entity", length = 255)
    private String targetEntity;

    @Column(name = "predicted_value", precision = 18, scale = 4)
    private BigDecimal predictedValue;

    @Column(name = "confidence", precision = 5, scale = 4)
    private BigDecimal confidence;

    @Column(name = "prediction_for")
    private LocalDate predictionFor;

    @Column(name = "actual_value", precision = 18, scale = 4)
    private BigDecimal actualValue;
}
