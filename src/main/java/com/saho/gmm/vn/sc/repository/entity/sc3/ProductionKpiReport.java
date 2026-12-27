package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "production_kpi_reports")
@Getter
@Setter
public class ProductionKpiReport extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "report_date")
    private LocalDate reportDate;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "report_type", length = 50)
    private String reportType;

    @Column(name = "machine_id", length = 36)
    private String machineId;

    @Column(name = "department_id", length = 36)
    private String departmentId;

    @Column(name = "labor_productivity", precision = 10, scale = 4)
    private BigDecimal laborProductivity;

    @Column(name = "machine_efficiency", precision = 5, scale = 2)
    private BigDecimal machineEfficiency;

    @Column(name = "material_utilization_rate", precision = 5, scale = 2)
    private BigDecimal materialUtilizationRate;

    @Column(name = "on_time_completion_rate", precision = 5, scale = 2)
    private BigDecimal onTimeCompletionRate;

    @Column(name = "defect_rate", precision = 5, scale = 2)
    private BigDecimal defectRate;

    @Column(name = "total_production_qty", precision = 18, scale = 3)
    private BigDecimal totalProductionQty;

    @Column(name = "total_waste_qty", precision = 18, scale = 3)
    private BigDecimal totalWasteQty;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
