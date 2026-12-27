package com.saho.gmm.vn.sc.repository.entity.sc11;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "data_sync_configs")
@Getter
@Setter
public class DataSyncConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "system_id", length = 36)
    private String systemId;

    @Column(name = "config_code", length = 100)
    private String configCode;

    @Column(name = "entity_type", length = 100)
    private String entityType;

    @Column(name = "sync_direction", length = 50)
    private String syncDirection;

    @Column(name = "schedule_type", length = 50)
    private String scheduleType;

    @Column(name = "cron_expression", length = 100)
    private String cronExpression;

    @Column(name = "field_mapping", columnDefinition = "jsonb")
    private String fieldMapping;

    @Column(name = "filter_conditions", columnDefinition = "jsonb")
    private String filterConditions;

    @Column(name = "conflict_strategy", length = 50)
    private String conflictStrategy;

    @Column(name = "is_active")
    private Boolean isActive;
}
