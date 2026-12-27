package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "customer_behavior_logs")
@Getter
@Setter
public class CustomerBehaviorLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "customer_id", length = 36)
    private String customerId;

    @Column(name = "product_id", length = 36)
    private String productId;

    @Column(name = "behavior_type", length = 50)
    private String behaviorType;

    @Column(name = "recorded_at")
    private OffsetDateTime recordedAt;

    @Column(name = "channel", length = 50)
    private String channel;

    @Column(name = "metadata", columnDefinition = "jsonb")
    private String metadata;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
