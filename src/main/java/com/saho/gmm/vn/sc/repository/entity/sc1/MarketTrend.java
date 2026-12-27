package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;

@Entity
@Table(name = "market_trends")
@Getter
@Setter
public class MarketTrend extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "trend_type", length = 100)
    private String trendType;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "impact_level", length = 20)
    private String impactLevel;

    @Column(name = "data_source_id", length = 36)
    private String dataSourceId;
}
