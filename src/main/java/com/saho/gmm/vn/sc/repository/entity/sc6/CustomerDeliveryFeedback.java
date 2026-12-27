package com.saho.gmm.vn.sc.repository.entity.sc6;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "customer_delivery_feedback")
@Getter
@Setter
public class CustomerDeliveryFeedback extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "delivery_record_id", length = 36)
    private String deliveryRecordId;

    @Column(name = "rating")
    private Short rating;

    @Column(name = "delivery_time_rating")
    private Short deliveryTimeRating;

    @Column(name = "quality_rating")
    private Short qualityRating;

    @Column(name = "comments", columnDefinition = "TEXT")
    private String comments;

    @Column(name = "channel", length = 50)
    private String channel;

    @Column(name = "submitted_at")
    private OffsetDateTime submittedAt;
}
