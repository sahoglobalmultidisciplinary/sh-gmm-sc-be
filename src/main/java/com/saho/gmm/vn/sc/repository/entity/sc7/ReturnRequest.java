package com.saho.gmm.vn.sc.repository.entity.sc7;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "return_requests")
@Getter
@Setter
public class ReturnRequest extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "order_id", length = 36)
    private String orderId;

    @Column(name = "customer_id", length = 36)
    private String customerId;

    @Column(name = "request_date")
    private OffsetDateTime requestDate;

    @Column(name = "reason", columnDefinition = "TEXT")
    private String reason;

    @Column(name = "return_type", length = 50)
    private String returnType;

    @Column(name = "total_refund_amount", precision = 18, scale = 2)
    private BigDecimal totalRefundAmount;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "processed_by", length = 255)
    private String processedBy;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
