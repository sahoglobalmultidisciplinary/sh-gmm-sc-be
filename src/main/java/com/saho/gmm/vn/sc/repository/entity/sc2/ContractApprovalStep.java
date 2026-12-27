package com.saho.gmm.vn.sc.repository.entity.sc2;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "contract_approval_steps")
@Getter
@Setter
public class ContractApprovalStep extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "contract_id", length = 36)
    private String contractId;

    @Column(name = "step_order")
    private Short stepOrder;

    @Column(name = "approver_name", length = 255)
    private String approverName;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "approved_at")
    private OffsetDateTime approvedAt;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
