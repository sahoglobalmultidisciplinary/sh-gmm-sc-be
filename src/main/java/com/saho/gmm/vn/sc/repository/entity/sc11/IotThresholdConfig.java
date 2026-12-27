package com.saho.gmm.vn.sc.repository.entity.sc11;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "iot_threshold_configs")
@Getter
@Setter
public class IotThresholdConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "device_id", length = 36)
    private String deviceId;

    @Column(name = "metric_type", length = 100)
    private String metricType;

    @Column(name = "unit", length = 20)
    private String unit;

    @Column(name = "min_value", precision = 12, scale = 4)
    private BigDecimal minValue;

    @Column(name = "max_value", precision = 12, scale = 4)
    private BigDecimal maxValue;

    @Column(name = "warning_min", precision = 12, scale = 4)
    private BigDecimal warningMin;

    @Column(name = "warning_max", precision = 12, scale = 4)
    private BigDecimal warningMax;

    @Column(name = "alert_on_breach")
    private Boolean alertOnBreach;

    @Column(name = "is_active")
    private Boolean isActive;
}
