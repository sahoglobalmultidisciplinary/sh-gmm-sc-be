package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "warehouse_locations")
@Getter
@Setter
public class WarehouseLocation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "zone_id", length = 36)
    private String zoneId;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "aisle", length = 50)
    private String aisle;

    @Column(name = "shelf", length = 50)
    private String shelf;

    @Column(name = "bin", length = 50)
    private String bin;

    @Column(name = "capacity", precision = 18, scale = 3)
    private BigDecimal capacity;

    @Column(name = "is_occupied")
    private Boolean isOccupied;

    @Column(name = "is_active")
    private Boolean isActive;
}
