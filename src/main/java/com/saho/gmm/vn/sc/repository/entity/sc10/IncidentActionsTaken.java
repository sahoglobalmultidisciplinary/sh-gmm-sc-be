package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "incident_actions_taken")
@Getter
@Setter
public class IncidentActionsTaken extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "incident_id", length = 36)
    private String incidentId;

    @Column(name = "action_id", length = 36)
    private String actionId;

    @Column(name = "action_name", length = 255)
    private String actionName;

    @Column(name = "performed_by", length = 255)
    private String performedBy;

    @Column(name = "performed_at")
    private OffsetDateTime performedAt;

    @Column(name = "outcome", columnDefinition = "TEXT")
    private String outcome;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
