package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "production_capacity_analyses")
@Getter
@Setter
public class ProductionCapacityAnalysis extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "analysis_date")
    private LocalDate analysisDate;

    @Column(name = "machine_id", length = 36)
    private String machineId;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "available_capacity", precision = 18, scale = 3)
    private BigDecimal availableCapacity;

    @Column(name = "used_capacity", precision = 18, scale = 3)
    private BigDecimal usedCapacity;

    @Column(name = "utilization_rate", precision = 5, scale = 2)
    private BigDecimal utilizationRate;

    @Column(name = "bottleneck_flag")
    private Boolean bottleneckFlag;

    @Column(name = "bottleneck_detail", columnDefinition = "TEXT")
    private String bottleneckDetail;

    @Column(name = "suggestion", columnDefinition = "TEXT")
    private String suggestion;
}
