package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "compliance_violations")
@Getter
@Setter
public class ComplianceViolation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "audit_id", length = 36)
    private String auditId;

    @Column(name = "regulation_id", length = 36)
    private String regulationId;

    @Column(name = "violation_code", length = 100)
    private String violationCode;

    @Column(name = "violation_type", length = 100)
    private String violationType;

    @Column(name = "severity", length = 50)
    private String severity;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "detected_at")
    private OffsetDateTime detectedAt;

    @Column(name = "corrective_action", columnDefinition = "TEXT")
    private String correctiveAction;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "resolved_at")
    private OffsetDateTime resolvedAt;

    @Column(name = "status", length = 50)
    private String status;
}
