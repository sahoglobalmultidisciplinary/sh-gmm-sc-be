package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "machine_performance_logs")
@Getter
@Setter
public class MachinePerformanceLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "machine_id", length = 36)
    private String machineId;

    @Column(name = "recorded_at")
    private OffsetDateTime recordedAt;

    @Column(name = "operating_hours", precision = 6, scale = 2)
    private BigDecimal operatingHours;

    @Column(name = "downtime_hours", precision = 6, scale = 2)
    private BigDecimal downtimeHours;

    @Column(name = "utilization_rate", precision = 5, scale = 2)
    private BigDecimal utilizationRate;

    @Column(name = "output_count", precision = 18, scale = 3)
    private BigDecimal outputCount;

    @Column(name = "defect_count", precision = 18, scale = 3)
    private BigDecimal defectCount;

    @Column(name = "oee_score", precision = 5, scale = 2)
    private BigDecimal oeeScore;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
