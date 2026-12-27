package com.saho.gmm.vn.sc.repository.entity.sc6;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "dispatch_orders")
@Getter
@Setter
public class DispatchOrder extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "plan_item_id", length = 36)
    private String planItemId;

    @Column(name = "distributor_id", length = 36)
    private String distributorId;

    @Column(name = "dispatch_date")
    private OffsetDateTime dispatchDate;

    @Column(name = "expected_delivery")
    private OffsetDateTime expectedDelivery;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
