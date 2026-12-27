package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "compliance_reports")
@Getter
@Setter
public class ComplianceReport extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "report_code", length = 100)
    private String reportCode;

    @Column(name = "report_name", length = 255)
    private String reportName;

    @Column(name = "regulation_id", length = 36)
    private String regulationId;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "submitted_to", length = 255)
    private String submittedTo;

    @Column(name = "submitted_at")
    private OffsetDateTime submittedAt;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "report_data", columnDefinition = "jsonb")
    private String reportData;

    @Column(name = "document_url", columnDefinition = "TEXT")
    private String documentUrl;
}
