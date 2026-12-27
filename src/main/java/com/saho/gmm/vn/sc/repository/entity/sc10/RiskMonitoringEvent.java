package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "risk_monitoring_events")
@Getter
@Setter
public class RiskMonitoringEvent extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "source_id", length = 36)
    private String sourceId;

    @Column(name = "event_code", length = 100)
    private String eventCode;

    @Column(name = "event_type", length = 100)
    private String eventType;

    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "severity", length = 50)
    private String severity;

    @Column(name = "probability", precision = 5, scale = 2)
    private BigDecimal probability;

    @Column(name = "affected_region", length = 255)
    private String affectedRegion;

    @Column(name = "affected_routes", columnDefinition = "TEXT")
    private String affectedRoutes;

    @Column(name = "affected_suppliers", columnDefinition = "TEXT")
    private String affectedSuppliers;

    @Column(name = "raw_data", columnDefinition = "jsonb")
    private String rawData;

    @Column(name = "detected_at")
    private OffsetDateTime detectedAt;

    @Column(name = "expires_at")
    private OffsetDateTime expiresAt;

    @Column(name = "status", length = 50)
    private String status;
}
