package com.saho.gmm.vn.sc.repository.entity.sc8;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;

@Entity
@Table(name = "partner_certifications")
@Getter
@Setter
public class PartnerCertification extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "partner_id", length = 36)
    private String partnerId;

    @Column(name = "cert_name", length = 255)
    private String certName;

    @Column(name = "cert_code", length = 100)
    private String certCode;

    @Column(name = "issuing_body", length = 255)
    private String issuingBody;

    @Column(name = "issued_date")
    private LocalDate issuedDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "document_url", columnDefinition = "TEXT")
    private String documentUrl;

    @Column(name = "status", length = 50)
    private String status;
}
