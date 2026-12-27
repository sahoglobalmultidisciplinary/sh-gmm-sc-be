package com.saho.gmm.vn.sc.repository.entity.sc11;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "integration_systems")
@Getter
@Setter
public class IntegrationSystem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "system_code", length = 100)
    private String systemCode;

    @Column(name = "system_name", length = 255)
    private String systemName;

    @Column(name = "system_type", length = 100)
    private String systemType;

    @Column(name = "vendor", length = 255)
    private String vendor;

    @Column(name = "base_url", columnDefinition = "TEXT")
    private String baseUrl;

    @Column(name = "auth_type", length = 50)
    private String authType;

    @Column(name = "auth_config", columnDefinition = "jsonb")
    private String authConfig;

    @Column(name = "data_format", length = 50)
    private String dataFormat;

    @Column(name = "protocol", length = 50)
    private String protocol;

    @Column(name = "sync_direction", length = 50)
    private String syncDirection;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "last_connected_at")
    private OffsetDateTime lastConnectedAt;
}
