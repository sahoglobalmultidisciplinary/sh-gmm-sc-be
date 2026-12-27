package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "raw_materials")
@Getter
@Setter
public class RawMaterial extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "unit", length = 50)
    private String unit;

    @Column(name = "category", length = 100)
    private String category;

    @Column(name = "quality_grade", length = 50)
    private String qualityGrade;

    @Column(name = "shelf_life_days")
    private Integer shelfLifeDays;

    @Column(name = "min_stock_level", precision = 18, scale = 3)
    private BigDecimal minStockLevel;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "is_active")
    private Boolean isActive;
}
