package com.saho.gmm.vn.sc.repository.entity.sc7;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "order_sync_logs")
@Getter
@Setter
public class OrderSyncLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "channel_id", length = 36)
    private String channelId;

    @Column(name = "sync_type", length = 50)
    private String syncType;

    @Column(name = "records_synced")
    private Integer recordsSynced;

    @Column(name = "records_failed")
    private Integer recordsFailed;

    @Column(name = "error_details", columnDefinition = "jsonb")
    private String errorDetails;

    @Column(name = "synced_at")
    private OffsetDateTime syncedAt;

    @Column(name = "status", length = 50)
    private String status;
}
