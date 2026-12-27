package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "risk_data_sources")
@Getter
@Setter
public class RiskDataSource extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "source_code", length = 100)
    private String sourceCode;

    @Column(name = "source_name", length = 255)
    private String sourceName;

    @Column(name = "source_type", length = 100)
    private String sourceType;

    @Column(name = "endpoint_url", columnDefinition = "TEXT")
    private String endpointUrl;

    @Column(name = "auth_config", columnDefinition = "jsonb")
    private String authConfig;

    @Column(name = "polling_interval_min")
    private Integer pollingIntervalMin;

    @Column(name = "last_fetched_at")
    private OffsetDateTime lastFetchedAt;

    @Column(name = "is_active")
    private Boolean isActive;
}
