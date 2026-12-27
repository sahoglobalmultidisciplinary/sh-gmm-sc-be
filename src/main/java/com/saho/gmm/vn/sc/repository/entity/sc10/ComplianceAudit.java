package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "compliance_audits")
@Getter
@Setter
public class ComplianceAudit extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "audit_code", length = 100)
    private String auditCode;

    @Column(name = "audit_name", length = 255)
    private String auditName;

    @Column(name = "audit_type", length = 100)
    private String auditType;

    @Column(name = "regulation_ids", length = 36)
    private String regulationIds;

    @Column(name = "audited_entity", length = 255)
    private String auditedEntity;

    @Column(name = "audited_entity_type", length = 100)
    private String auditedEntityType;

    @Column(name = "scheduled_date")
    private LocalDate scheduledDate;

    @Column(name = "completed_date")
    private LocalDate completedDate;

    @Column(name = "auditor", length = 255)
    private String auditor;

    @Column(name = "overall_result", length = 50)
    private String overallResult;

    @Column(name = "compliance_score", precision = 5, scale = 2)
    private BigDecimal complianceScore;

    @Column(name = "findings", columnDefinition = "TEXT")
    private String findings;

    @Column(name = "recommendations", columnDefinition = "TEXT")
    private String recommendations;

    @Column(name = "status", length = 50)
    private String status;
}
