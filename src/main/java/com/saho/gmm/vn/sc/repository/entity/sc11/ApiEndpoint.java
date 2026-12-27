package com.saho.gmm.vn.sc.repository.entity.sc11;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "api_endpoints")
@Getter
@Setter
public class ApiEndpoint extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "system_id", length = 36)
    private String systemId;

    @Column(name = "endpoint_code", length = 100)
    private String endpointCode;

    @Column(name = "endpoint_name", length = 255)
    private String endpointName;

    @Column(name = "http_method", length = 10)
    private String httpMethod;

    @Column(name = "path", columnDefinition = "TEXT")
    private String path;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "request_schema", columnDefinition = "jsonb")
    private String requestSchema;

    @Column(name = "response_schema", columnDefinition = "jsonb")
    private String responseSchema;

    @Column(name = "auth_required")
    private Boolean authRequired;

    @Column(name = "rate_limit_per_min")
    private Integer rateLimitPerMin;

    @Column(name = "is_active")
    private Boolean isActive;
}
