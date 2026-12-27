package com.saho.gmm.vn.sc.repository.entity.sc8;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "partner_notifications")
@Getter
@Setter
public class PartnerNotification extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "partner_id", length = 36)
    private String partnerId;

    @Column(name = "notification_type", length = 100)
    private String notificationType;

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
