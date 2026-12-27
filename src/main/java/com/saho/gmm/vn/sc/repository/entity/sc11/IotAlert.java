package com.saho.gmm.vn.sc.repository.entity.sc11;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "iot_alerts")
@Getter
@Setter
public class IotAlert extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "device_id", length = 36)
    private String deviceId;

    @Column(name = "threshold_config_id", length = 36)
    private String thresholdConfigId;

    @Column(name = "reading_id", length = 36)
    private String readingId;

    @Column(name = "alert_type", length = 100)
    private String alertType;

    @Column(name = "metric_type", length = 100)
    private String metricType;

    @Column(name = "measured_value", precision = 12, scale = 4)
    private BigDecimal measuredValue;

    @Column(name = "threshold_value", precision = 12, scale = 4)
    private BigDecimal thresholdValue;

    @Column(name = "severity", length = 50)
    private String severity;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Column(name = "triggered_at")
    private OffsetDateTime triggeredAt;

    @Column(name = "acknowledged_at")
    private OffsetDateTime acknowledgedAt;

    @Column(name = "acknowledged_by", length = 255)
    private String acknowledgedBy;

    @Column(name = "resolved_at")
    private OffsetDateTime resolvedAt;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "auto_action_taken", columnDefinition = "TEXT")
    private String autoActionTaken;
}
