package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "location_inventory")
@Getter
@Setter
public class LocationInventory extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "location_id", length = 36)
    private String locationId;

    @Column(name = "quantity", precision = 18, scale = 3)
    private BigDecimal quantity;

    @Column(name = "lot_number", length = 100)
    private String lotNumber;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "sort_strategy", length = 20)
    private String sortStrategy;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "received_at")
    private OffsetDateTime receivedAt;
}
