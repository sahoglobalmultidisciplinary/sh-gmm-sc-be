package com.saho.gmm.vn.sc.repository.entity.sc5;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "shipments")
@Getter
@Setter
public class Shipment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "schedule_id", length = 36)
    private String scheduleId;

    @Column(name = "carrier_id", length = 36)
    private String carrierId;

    @Column(name = "shipper_ref_id", length = 36)
    private String shipperRefId;

    @Column(name = "shipper_ref_type", length = 100)
    private String shipperRefType;

    @Column(name = "origin", columnDefinition = "TEXT")
    private String origin;

    @Column(name = "destination", columnDefinition = "TEXT")
    private String destination;

    @Column(name = "weight_kg", precision = 10, scale = 3)
    private BigDecimal weightKg;

    @Column(name = "volume_m3", precision = 10, scale = 3)
    private BigDecimal volumeM3;

    @Column(name = "status", length = 50)
    private String status;
}
