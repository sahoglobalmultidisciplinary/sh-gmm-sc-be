package com.saho.gmm.vn.sc.repository.entity.sc11;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "api_credentials")
@Getter
@Setter
public class ApiCredential extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "system_id", length = 36)
    private String systemId;

    @Column(name = "credential_name", length = 255)
    private String credentialName;

    @Column(name = "auth_type", length = 50)
    private String authType;

    @Column(name = "client_id", length = 255)
    private String clientId;

    @Column(name = "credential_hash", columnDefinition = "TEXT")
    private String credentialHash;

    @Column(name = "scopes", columnDefinition = "TEXT")
    private String scopes;

    @Column(name = "expires_at")
    private OffsetDateTime expiresAt;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "last_used_at")
    private OffsetDateTime lastUsedAt;
}
