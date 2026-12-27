package com.saho.gmm.vn.sc.repository.entity.sc2;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "contract_documents")
@Getter
@Setter
public class ContractDocument extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "contract_id", length = 36)
    private String contractId;

    @Column(name = "document_type", length = 100)
    private String documentType;

    @Column(name = "file_name", length = 255)
    private String fileName;

    @Column(name = "file_path", columnDefinition = "TEXT")
    private String filePath;

    @Column(name = "uploaded_at")
    private OffsetDateTime uploadedAt;

    @Column(name = "is_signed")
    private Boolean isSigned;
}
