package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "kpi_definitions")
@Getter
@Setter
public class KpiDefinition extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "category", length = 100)
    private String category;

    @Column(name = "unit", length = 50)
    private String unit;

    @Column(name = "target_value", precision = 18, scale = 4)
    private BigDecimal targetValue;

    @Column(name = "warning_threshold", precision = 18, scale = 4)
    private BigDecimal warningThreshold;

    @Column(name = "critical_threshold", precision = 18, scale = 4)
    private BigDecimal criticalThreshold;

    @Column(name = "higher_is_better")
    private Boolean higherIsBetter;

    @Column(name = "is_active")
    private Boolean isActive;
}
