package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "cost_records")
@Getter
@Setter
public class CostRecord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "cost_date")
    private LocalDate costDate;

    @Column(name = "cost_category", length = 100)
    private String costCategory;

    @Column(name = "cost_type", length = 50)
    private String costType;

    @Column(name = "amount", precision = 18, scale = 2)
    private BigDecimal amount;

    @Column(name = "currency", length = 10)
    private String currency;

    @Column(name = "reference_id", length = 36)
    private String referenceId;

    @Column(name = "reference_type", length = 100)
    private String referenceType;

    @Column(name = "segment", length = 255)
    private String segment;

    @Column(name = "recorded_by", length = 255)
    private String recordedBy;
}
