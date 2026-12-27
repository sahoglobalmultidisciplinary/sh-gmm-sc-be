package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "warehouse_zones")
@Getter
@Setter
public class WarehouseZone extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "zone_type", length = 100)
    private String zoneType;

    @Column(name = "capacity", precision = 18, scale = 3)
    private BigDecimal capacity;

    @Column(name = "capacity_unit", length = 50)
    private String capacityUnit;

    @Column(name = "is_active")
    private Boolean isActive;
}
