package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "market_data_records")
@Getter
@Setter
public class MarketDataRecord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "source_id", length = 36)
    private String sourceId;

    @Column(name = "product_id", length = 36)
    private String productId;

    @Column(name = "recorded_date")
    private LocalDate recordedDate;

    @Column(name = "data_type", length = 100)
    private String dataType;

    @Column(name = "value", precision = 18, scale = 4)
    private BigDecimal value;

    @Column(name = "metadata", columnDefinition = "jsonb")
    private String metadata;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
