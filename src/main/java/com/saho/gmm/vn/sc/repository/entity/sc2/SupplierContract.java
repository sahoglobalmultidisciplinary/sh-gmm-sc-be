package com.saho.gmm.vn.sc.repository.entity.sc2;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "supplier_contracts")
@Getter
@Setter
public class SupplierContract extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "supplier_id", length = 36)
    private String supplierId;

    @Column(name = "contract_number", length = 100)
    private String contractNumber;

    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "contract_type", length = 100)
    private String contractType;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "value", precision = 18, scale = 2)
    private BigDecimal value;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "auto_reminder_days")
    private Integer autoReminderDays;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
