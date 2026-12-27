package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "machines")
@Getter
@Setter
public class Machine extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "machine_type", length = 100)
    private String machineType;

    @Column(name = "manufacturer", length = 255)
    private String manufacturer;

    @Column(name = "model_number", length = 100)
    private String modelNumber;

    @Column(name = "purchase_date")
    private LocalDate purchaseDate;

    @Column(name = "capacity", precision = 18, scale = 3)
    private BigDecimal capacity;

    @Column(name = "capacity_unit", length = 50)
    private String capacityUnit;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "location", length = 255)
    private String location;

    @Column(name = "is_active")
    private Boolean isActive;
}
