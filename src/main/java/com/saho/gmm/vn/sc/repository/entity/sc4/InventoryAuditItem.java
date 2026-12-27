package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "inventory_audit_items")
@Getter
@Setter
public class InventoryAuditItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "audit_session_id", length = 36)
    private String auditSessionId;

    @Column(name = "location_id", length = 36)
    private String locationId;

    @Column(name = "system_qty", precision = 18, scale = 3)
    private BigDecimal systemQty;

    @Column(name = "counted_qty", precision = 18, scale = 3)
    private BigDecimal countedQty;

    @Column(name = "discrepancy", precision = 18, scale = 3)
    private BigDecimal discrepancy;

    @Column(name = "lot_number", length = 100)
    private String lotNumber;

    @Column(name = "scan_method", length = 50)
    private String scanMethod;

    @Column(name = "counted_at")
    private OffsetDateTime countedAt;

    @Column(name = "counted_by", length = 255)
    private String countedBy;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
