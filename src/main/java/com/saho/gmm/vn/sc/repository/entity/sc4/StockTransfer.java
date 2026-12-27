package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "stock_transfers")
@Getter
@Setter
public class StockTransfer extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "from_location_id", length = 36)
    private String fromLocationId;

    @Column(name = "to_location_id", length = 36)
    private String toLocationId;

    @Column(name = "transfer_date")
    private OffsetDateTime transferDate;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "initiated_by", length = 255)
    private String initiatedBy;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
