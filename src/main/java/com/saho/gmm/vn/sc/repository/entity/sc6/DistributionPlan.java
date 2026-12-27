package com.saho.gmm.vn.sc.repository.entity.sc6;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;

@Entity
@Table(name = "distribution_plans")
@Getter
@Setter
public class DistributionPlan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "channel_id", length = 36)
    private String channelId;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "plan_type", length = 50)
    private String planType;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "total_orders")
    private Integer totalOrders;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
