package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "optimization_recommendations")
@Getter
@Setter
public class OptimizationRecommendation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "model_id", length = 36)
    private String modelId;

    @Column(name = "recommendation_type", length = 100)
    private String recommendationType;

    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "estimated_savings", precision = 18, scale = 2)
    private BigDecimal estimatedSavings;

    @Column(name = "priority", length = 50)
    private String priority;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "implemented_at")
    private OffsetDateTime implementedAt;
}
