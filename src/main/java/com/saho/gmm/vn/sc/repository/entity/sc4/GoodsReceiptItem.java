package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "goods_receipt_items")
@Getter
@Setter
public class GoodsReceiptItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "receipt_id", length = 36)
    private String receiptId;

    @Column(name = "location_id", length = 36)
    private String locationId;

    @Column(name = "expected_qty", precision = 18, scale = 3)
    private BigDecimal expectedQty;

    @Column(name = "received_qty", precision = 18, scale = 3)
    private BigDecimal receivedQty;

    @Column(name = "lot_number", length = 100)
    private String lotNumber;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "operator", length = 255)
    private String operator;

    @Column(name = "scan_method", length = 50)
    private String scanMethod;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
