package com.saho.gmm.vn.sc.repository.entity.sc7;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "order_reports")
@Getter
@Setter
public class OrderReport extends BaseEntity {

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

    @Column(name = "channel_id", length = 36)
    private String channelId;

    @Column(name = "total_orders")
    private Integer totalOrders;

    @Column(name = "confirmed_orders")
    private Integer confirmedOrders;

    @Column(name = "delivered_orders")
    private Integer deliveredOrders;

    @Column(name = "cancelled_orders")
    private Integer cancelledOrders;

    @Column(name = "returned_orders")
    private Integer returnedOrders;

    @Column(name = "on_time_delivery_rate", precision = 5, scale = 2)
    private BigDecimal onTimeDeliveryRate;

    @Column(name = "avg_processing_time_hrs", precision = 8, scale = 2)
    private BigDecimal avgProcessingTimeHrs;

    @Column(name = "total_revenue", precision = 18, scale = 2)
    private BigDecimal totalRevenue;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
