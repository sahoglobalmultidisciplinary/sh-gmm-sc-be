package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "performance_report_metrics")
@Getter
@Setter
public class PerformanceReportMetric extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "report_id", length = 36)
    private String reportId;

    @Column(name = "kpi_id", length = 36)
    private String kpiId;

    @Column(name = "actual_value", precision = 18, scale = 4)
    private BigDecimal actualValue;

    @Column(name = "target_value", precision = 18, scale = 4)
    private BigDecimal targetValue;

    @Column(name = "variance", precision = 18, scale = 4)
    private BigDecimal variance;

    @Column(name = "recorded_at")
    private OffsetDateTime recordedAt;
}
