package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "inventory_audit_sessions")
@Getter
@Setter
public class InventoryAuditSession extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "zone_id", length = 36)
    private String zoneId;

    @Column(name = "audit_type", length = 50)
    private String auditType;

    @Column(name = "scheduled_at")
    private OffsetDateTime scheduledAt;

    @Column(name = "started_at")
    private OffsetDateTime startedAt;

    @Column(name = "completed_at")
    private OffsetDateTime completedAt;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "conducted_by", length = 255)
    private String conductedBy;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
