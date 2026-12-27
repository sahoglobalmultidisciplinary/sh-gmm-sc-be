package com.saho.gmm.vn.sc.repository.entity.sc7;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "order_notifications")
@Getter
@Setter
public class OrderNotification extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "order_id", length = 36)
    private String orderId;

    @Column(name = "recipient_type", length = 50)
    private String recipientType;

    @Column(name = "channel", length = 50)
    private String channel;

    @Column(name = "subject", length = 255)
    private String subject;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @Column(name = "sent_at")
    private OffsetDateTime sentAt;

    @Column(name = "status", length = 50)
    private String status;
}
