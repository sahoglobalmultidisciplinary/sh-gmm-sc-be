package com.saho.gmm.vn.sc.repository.entity.sc11;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "api_request_logs")
@Getter
@Setter
public class ApiRequestLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "endpoint_id", length = 36)
    private String endpointId;

    @Column(name = "credential_id", length = 36)
    private String credentialId;

    @Column(name = "system_id", length = 36)
    private String systemId;

    @Column(name = "method", length = 10)
    private String method;

    @Column(name = "path", columnDefinition = "TEXT")
    private String path;

    @Column(name = "status_code")
    private Integer statusCode;

    @Column(name = "request_body_size")
    private Integer requestBodySize;

    @Column(name = "response_body_size")
    private Integer responseBodySize;

    @Column(name = "duration_ms")
    private Integer durationMs;

    @Column(name = "ip_address", length = 50)
    private String ipAddress;

    @Column(name = "is_error")
    private Boolean isError;

    @Column(name = "error_message", columnDefinition = "TEXT")
    private String errorMessage;

    @Column(name = "requested_at")
    private OffsetDateTime requestedAt;
}
