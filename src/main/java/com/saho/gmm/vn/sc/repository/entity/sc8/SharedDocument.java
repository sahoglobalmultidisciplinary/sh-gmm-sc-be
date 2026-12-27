package com.saho.gmm.vn.sc.repository.entity.sc8;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "shared_documents")
@Getter
@Setter
public class SharedDocument extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "partner_id", length = 36)
    private String partnerId;

    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "document_type", length = 100)
    private String documentType;

    @Column(name = "file_url", columnDefinition = "TEXT")
    private String fileUrl;

    @Column(name = "is_confidential")
    private Boolean isConfidential;

    @Column(name = "shared_by", length = 255)
    private String sharedBy;

    @Column(name = "expires_at")
    private OffsetDateTime expiresAt;

    @Column(name = "status", length = 50)
    private String status;
}
