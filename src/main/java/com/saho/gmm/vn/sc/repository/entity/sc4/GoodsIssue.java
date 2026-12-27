package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "goods_issues")
@Getter
@Setter
public class GoodsIssue extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "dest_type", length = 50)
    private String destType;

    @Column(name = "dest_ref_id", length = 36)
    private String destRefId;

    @Column(name = "issue_date")
    private OffsetDateTime issueDate;

    @Column(name = "issued_by", length = 255)
    private String issuedBy;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
