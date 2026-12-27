package com.saho.gmm.vn.sc.repository.entity.sc11;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "iot_devices")
@Getter
@Setter
public class IotDevice extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "device_code", length = 100)
    private String deviceCode;

    @Column(name = "device_name", length = 255)
    private String deviceName;

    @Column(name = "device_type", length = 100)
    private String deviceType;

    @Column(name = "serial_number", length = 255)
    private String serialNumber;

    @Column(name = "manufacturer", length = 255)
    private String manufacturer;

    @Column(name = "firmware_version", length = 50)
    private String firmwareVersion;

    @Column(name = "attached_to", length = 255)
    private String attachedTo;

    @Column(name = "attached_to_type", length = 100)
    private String attachedToType;

    @Column(name = "location_lat", precision = 10, scale = 7)
    private BigDecimal locationLat;

    @Column(name = "location_lng", precision = 10, scale = 7)
    private BigDecimal locationLng;

    @Column(name = "battery_pct", precision = 5, scale = 2)
    private BigDecimal batteryPct;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "last_seen_at")
    private OffsetDateTime lastSeenAt;
}
