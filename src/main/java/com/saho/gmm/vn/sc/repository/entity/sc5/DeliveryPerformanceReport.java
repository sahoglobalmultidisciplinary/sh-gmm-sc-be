package com.saho.gmm.vn.sc.repository.entity.sc5;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "delivery_performance_reports")
@Getter
@Setter
public class DeliveryPerformanceReport extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "carrier_id", length = 36)
    private String carrierId;

    @Column(name = "vehicle_id", length = 36)
    private String vehicleId;

    @Column(name = "driver_id", length = 36)
    private String driverId;

    @Column(name = "report_date")
    private LocalDate reportDate;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "total_deliveries")
    private Integer totalDeliveries;

    @Column(name = "on_time_count")
    private Integer onTimeCount;

    @Column(name = "on_time_rate", precision = 5, scale = 2)
    private BigDecimal onTimeRate;

    @Column(name = "avg_delay_minutes", precision = 8, scale = 2)
    private BigDecimal avgDelayMinutes;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
