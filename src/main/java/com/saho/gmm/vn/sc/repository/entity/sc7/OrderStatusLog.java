package com.saho.gmm.vn.sc.repository.entity.sc7;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "order_status_logs")
@Getter
@Setter
public class OrderStatusLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "order_id", length = 36)
    private String orderId;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "changed_by", length = 255)
    private String changedBy;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "source", length = 100)
    private String source;

    @Column(name = "changed_at")
    private OffsetDateTime changedAt;
}
