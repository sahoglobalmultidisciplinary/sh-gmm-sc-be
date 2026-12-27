package com.saho.gmm.vn.sc.repository.entity.sc5;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "carrier_api_configs")
@Getter
@Setter
public class CarrierApiConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "carrier_id", length = 36)
    private String carrierId;

    @Column(name = "api_base_url", columnDefinition = "TEXT")
    private String apiBaseUrl;

    @Column(name = "api_key_ref", length = 255)
    private String apiKeyRef;

    @Column(name = "auth_type", length = 50)
    private String authType;

    @Column(name = "sync_interval_minutes")
    private Integer syncIntervalMinutes;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "last_synced_at")
    private OffsetDateTime lastSyncedAt;
}
