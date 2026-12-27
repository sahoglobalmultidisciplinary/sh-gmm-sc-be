package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "supply_plans")
@Getter
@Setter
public class SupplyPlan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "budget", precision = 18, scale = 2)
    private BigDecimal budget;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
