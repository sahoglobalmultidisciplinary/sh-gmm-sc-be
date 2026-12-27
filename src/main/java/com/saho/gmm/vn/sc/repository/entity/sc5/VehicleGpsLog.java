package com.saho.gmm.vn.sc.repository.entity.sc5;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "vehicle_gps_logs")
@Getter
@Setter
public class VehicleGpsLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "vehicle_id", length = 36)
    private String vehicleId;

    @Column(name = "schedule_id", length = 36)
    private String scheduleId;

    @Column(name = "latitude", precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "speed_kmh", precision = 6, scale = 2)
    private BigDecimal speedKmh;

    @Column(name = "heading", precision = 5, scale = 2)
    private BigDecimal heading;

    @Column(name = "event_type", length = 50)
    private String eventType;

    @Column(name = "logged_at")
    private OffsetDateTime loggedAt;
}
