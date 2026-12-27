package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "seasonal_factors")
@Getter
@Setter
public class SeasonalFactor extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "product_id", length = 36)
    private String productId;

    @Column(name = "season_name", length = 100)
    private String seasonName;

    @Column(name = "month_start")
    private Short monthStart;

    @Column(name = "month_end")
    private Short monthEnd;

    @Column(name = "demand_multiplier", precision = 6, scale = 4)
    private BigDecimal demandMultiplier;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
