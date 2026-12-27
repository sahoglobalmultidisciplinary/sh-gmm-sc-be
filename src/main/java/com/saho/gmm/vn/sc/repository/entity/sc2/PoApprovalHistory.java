package com.saho.gmm.vn.sc.repository.entity.sc2;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "po_approval_history")
@Getter
@Setter
public class PoApprovalHistory extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "po_id", length = 36)
    private String poId;

    @Column(name = "step_order")
    private Short stepOrder;

    @Column(name = "action", length = 50)
    private String action;

    @Column(name = "action_at")
    private OffsetDateTime actionAt;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
