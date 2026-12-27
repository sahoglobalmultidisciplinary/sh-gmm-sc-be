package com.saho.gmm.vn.sc.repository.entity.sc5;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "delivery_schedules")
@Getter
@Setter
public class DeliverySchedule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "carrier_id", length = 36)
    private String carrierId;

    @Column(name = "vehicle_id", length = 36)
    private String vehicleId;

    @Column(name = "driver_id", length = 36)
    private String driverId;

    @Column(name = "scheduled_date")
    private LocalDate scheduledDate;

    @Column(name = "departure_time")
    private OffsetDateTime departureTime;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
