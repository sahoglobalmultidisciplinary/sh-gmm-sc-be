package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;

@Entity
@Table(name = "compliance_regulations")
@Getter
@Setter
public class ComplianceRegulation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "regulation_code", length = 100)
    private String regulationCode;

    @Column(name = "regulation_name", length = 255)
    private String regulationName;

    @Column(name = "regulation_type", length = 100)
    private String regulationType;

    @Column(name = "issuing_authority", length = 255)
    private String issuingAuthority;

    @Column(name = "country_region", length = 255)
    private String countryRegion;

    @Column(name = "effective_date")
    private LocalDate effectiveDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "requirements", columnDefinition = "TEXT")
    private String requirements;

    @Column(name = "penalty_info", columnDefinition = "TEXT")
    private String penaltyInfo;

    @Column(name = "document_url", columnDefinition = "TEXT")
    private String documentUrl;

    @Column(name = "is_active")
    private Boolean isActive;
}
