package com.saho.gmm.vn.sc.repository.entity.sc2;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "po_payment_schedules")
@Getter
@Setter
public class PoPaymentSchedule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "po_id", length = 36)
    private String poId;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "amount", precision = 18, scale = 2)
    private BigDecimal amount;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "paid_date")
    private LocalDate paidDate;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
