package com.saho.gmm.vn.sc.repository.entity.sc2;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "supplier_price_records")
@Getter
@Setter
public class SupplierPriceRecord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "supplier_id", length = 36)
    private String supplierId;

    @Column(name = "effective_date")
    private LocalDate effectiveDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "unit_price", precision = 18, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "currency", length = 10)
    private String currency;

    @Column(name = "price_threshold", precision = 18, scale = 2)
    private BigDecimal priceThreshold;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
