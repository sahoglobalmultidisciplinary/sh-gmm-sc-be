package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "risk_alerts")
@Getter
@Setter
public class RiskAlert extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "alert_code", length = 100)
    private String alertCode;

    @Column(name = "model_id", length = 36)
    private String modelId;

    @Column(name = "risk_type", length = 100)
    private String riskType;

    @Column(name = "severity", length = 50)
    private String severity;

    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "affected_entity", length = 255)
    private String affectedEntity;

    @Column(name = "detected_at")
    private OffsetDateTime detectedAt;

    @Column(name = "status", length = 50)
    private String status;
}
