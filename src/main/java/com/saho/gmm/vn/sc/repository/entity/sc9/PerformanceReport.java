package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "performance_reports")
@Getter
@Setter
public class PerformanceReport extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "report_code", length = 100)
    private String reportCode;

    @Column(name = "report_name", length = 255)
    private String reportName;

    @Column(name = "report_type", length = 100)
    private String reportType;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @Column(name = "source_modules", columnDefinition = "TEXT")
    private String sourceModules;

    @Column(name = "generated_by", length = 255)
    private String generatedBy;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "summary", columnDefinition = "TEXT")
    private String summary;

    @Column(name = "report_url", columnDefinition = "TEXT")
    private String reportUrl;

    @Column(name = "scheduled")
    private Boolean scheduled;

    @Column(name = "next_scheduled_at")
    private OffsetDateTime nextScheduledAt;
}
