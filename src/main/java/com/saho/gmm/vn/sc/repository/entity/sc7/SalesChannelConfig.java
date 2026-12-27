package com.saho.gmm.vn.sc.repository.entity.sc7;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "sales_channel_configs")
@Getter
@Setter
public class SalesChannelConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "channel_id", length = 36)
    private String channelId;

    @Column(name = "api_endpoint", columnDefinition = "TEXT")
    private String apiEndpoint;

    @Column(name = "api_key_ref", length = 255)
    private String apiKeyRef;

    @Column(name = "sync_interval_minutes")
    private Integer syncIntervalMinutes;

    @Column(name = "auto_confirm_orders")
    private Boolean autoConfirmOrders;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "last_synced_at")
    private OffsetDateTime lastSyncedAt;
}
