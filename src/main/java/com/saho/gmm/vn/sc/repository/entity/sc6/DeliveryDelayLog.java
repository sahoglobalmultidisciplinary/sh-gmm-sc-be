package com.saho.gmm.vn.sc.repository.entity.sc6;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "delivery_delay_logs")
@Getter
@Setter
public class DeliveryDelayLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "delivery_record_id", length = 36)
    private String deliveryRecordId;

    @Column(name = "delay_minutes")
    private Integer delayMinutes;

    @Column(name = "delay_reason", columnDefinition = "TEXT")
    private String delayReason;

    @Column(name = "root_cause", length = 100)
    private String rootCause;

    @Column(name = "recorded_by", length = 255)
    private String recordedBy;

    @Column(name = "recorded_at")
    private OffsetDateTime recordedAt;
}
