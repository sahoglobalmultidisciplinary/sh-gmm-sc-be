package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "incident_records")
@Getter
@Setter
public class IncidentRecord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "incident_code", length = 100)
    private String incidentCode;

    @Column(name = "scenario_id", length = 36)
    private String scenarioId;

    @Column(name = "event_id", length = 36)
    private String eventId;

    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "severity", length = 50)
    private String severity;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "detected_at")
    private OffsetDateTime detectedAt;

    @Column(name = "resolved_at")
    private OffsetDateTime resolvedAt;

    @Column(name = "response_summary", columnDefinition = "TEXT")
    private String responseSummary;

    @Column(name = "lessons_learned", columnDefinition = "TEXT")
    private String lessonsLearned;

    @Column(name = "created_by", length = 255)
    private String createdBy;
}
