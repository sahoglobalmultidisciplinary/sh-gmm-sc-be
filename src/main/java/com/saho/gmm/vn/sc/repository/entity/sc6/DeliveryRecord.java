package com.saho.gmm.vn.sc.repository.entity.sc6;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "delivery_records")
@Getter
@Setter
public class DeliveryRecord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "dispatch_order_id", length = 36)
    private String dispatchOrderId;

    @Column(name = "distributor_id", length = 36)
    private String distributorId;

    @Column(name = "delivery_date")
    private OffsetDateTime deliveryDate;

    @Column(name = "scheduled_delivery")
    private OffsetDateTime scheduledDelivery;

    @Column(name = "recipient_name", length = 255)
    private String recipientName;

    @Column(name = "recipient_signature", columnDefinition = "TEXT")
    private String recipientSignature;

    @Column(name = "delivery_proof_url", columnDefinition = "TEXT")
    private String deliveryProofUrl;

    @Column(name = "is_on_time")
    private Boolean isOnTime;

    @Column(name = "delay_minutes")
    private Integer delayMinutes;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
