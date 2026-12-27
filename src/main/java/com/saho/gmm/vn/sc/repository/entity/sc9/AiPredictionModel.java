package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "ai_prediction_models")
@Getter
@Setter
public class AiPredictionModel extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "model_code", length = 100)
    private String modelCode;

    @Column(name = "model_name", length = 255)
    private String modelName;

    @Column(name = "model_type", length = 100)
    private String modelType;

    @Column(name = "algorithm", length = 100)
    private String algorithm;

    @Column(name = "accuracy_score", precision = 5, scale = 4)
    private BigDecimal accuracyScore;

    @Column(name = "training_data_from")
    private LocalDate trainingDataFrom;

    @Column(name = "training_data_to")
    private LocalDate trainingDataTo;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "last_trained_at")
    private OffsetDateTime lastTrainedAt;
}
