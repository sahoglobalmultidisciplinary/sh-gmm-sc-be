package com.saho.gmm.vn.sc.repository.entity.sc5;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
public class Vehicle extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "carrier_id", length = 36)
    private String carrierId;

    @Column(name = "plate_number", length = 50)
    private String plateNumber;

    @Column(name = "vehicle_type", length = 100)
    private String vehicleType;

    @Column(name = "brand", length = 100)
    private String brand;

    @Column(name = "model", length = 100)
    private String model;

    @Column(name = "capacity_weight", precision = 18, scale = 3)
    private BigDecimal capacityWeight;

    @Column(name = "capacity_volume", precision = 18, scale = 3)
    private BigDecimal capacityVolume;

    @Column(name = "fuel_type", length = 50)
    private String fuelType;

    @Column(name = "gps_device_id", length = 255)
    private String gpsDeviceId;

    @Column(name = "status", length = 50)
    private String status;
}
