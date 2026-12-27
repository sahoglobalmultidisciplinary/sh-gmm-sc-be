package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "goods_receipts")
@Getter
@Setter
public class GoodsReceipt extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "source_type", length = 50)
    private String sourceType;

    @Column(name = "source_ref_id", length = 36)
    private String sourceRefId;

    @Column(name = "receipt_date")
    private OffsetDateTime receiptDate;

    @Column(name = "received_by", length = 255)
    private String receivedBy;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
