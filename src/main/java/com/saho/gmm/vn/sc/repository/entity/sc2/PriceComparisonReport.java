package com.saho.gmm.vn.sc.repository.entity.sc2;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "price_comparison_reports")
@Getter
@Setter
public class PriceComparisonReport extends BaseEntity {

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

    @Column(name = "min_price", precision = 18, scale = 2)
    private BigDecimal minPrice;

    @Column(name = "max_price", precision = 18, scale = 2)
    private BigDecimal maxPrice;

    @Column(name = "avg_price", precision = 18, scale = 2)
    private BigDecimal avgPrice;

    @Column(name = "best_supplier_id", length = 36)
    private String bestSupplierId;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
