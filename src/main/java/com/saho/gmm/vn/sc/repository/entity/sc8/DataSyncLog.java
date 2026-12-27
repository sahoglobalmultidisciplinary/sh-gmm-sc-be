package com.saho.gmm.vn.sc.repository.entity.sc8;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "data_sync_logs")
@Getter
@Setter
public class DataSyncLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "config_id", length = 36)
    private String configId;

    @Column(name = "sync_direction", length = 50)
    private String syncDirection;

    @Column(name = "data_type", length = 100)
    private String dataType;

    @Column(name = "records_synced")
    private Integer recordsSynced;

    @Column(name = "records_failed")
    private Integer recordsFailed;

    @Column(name = "error_details", columnDefinition = "jsonb")
    private String errorDetails;

    @Column(name = "synced_at")
    private OffsetDateTime syncedAt;
}
