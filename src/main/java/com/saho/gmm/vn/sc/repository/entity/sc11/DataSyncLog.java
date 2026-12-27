package com.saho.gmm.vn.sc.repository.entity.sc11;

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

    @Column(name = "system_id", length = 36)
    private String systemId;

    @Column(name = "sync_type", length = 50)
    private String syncType;

    @Column(name = "entity_type", length = 100)
    private String entityType;

    @Column(name = "records_processed")
    private Integer recordsProcessed;

    @Column(name = "records_success")
    private Integer recordsSuccess;

    @Column(name = "records_failed")
    private Integer recordsFailed;

    @Column(name = "started_at")
    private OffsetDateTime startedAt;

    @Column(name = "completed_at")
    private OffsetDateTime completedAt;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "error_details", columnDefinition = "jsonb")
    private String errorDetails;

    @Column(name = "triggered_by", length = 255)
    private String triggeredBy;
}
