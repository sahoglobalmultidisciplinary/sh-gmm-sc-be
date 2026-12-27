package com.saho.gmm.vn.sc.repository.entity.sc8;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "data_integration_configs")
@Getter
@Setter
public class DataIntegrationConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "partner_id", length = 36)
    private String partnerId;

    @Column(name = "integration_type", length = 100)
    private String integrationType;

    @Column(name = "direction", length = 50)
    private String direction;

    @Column(name = "endpoint_url", columnDefinition = "TEXT")
    private String endpointUrl;

    @Column(name = "api_key_ref", length = 255)
    private String apiKeyRef;

    @Column(name = "edi_standard", length = 50)
    private String ediStandard;

    @Column(name = "data_scope", length = 255)
    private String dataScope;

    @Column(name = "sync_interval_minutes")
    private Integer syncIntervalMinutes;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "last_synced_at")
    private OffsetDateTime lastSyncedAt;
}
