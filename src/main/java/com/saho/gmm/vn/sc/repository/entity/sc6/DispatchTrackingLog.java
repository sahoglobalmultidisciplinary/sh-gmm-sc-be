package com.saho.gmm.vn.sc.repository.entity.sc6;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "dispatch_tracking_logs")
@Getter
@Setter
public class DispatchTrackingLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "dispatch_order_id", length = 36)
    private String dispatchOrderId;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "location", columnDefinition = "TEXT")
    private String location;

    @Column(name = "latitude", precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "logged_by", length = 255)
    private String loggedBy;

    @Column(name = "logged_at")
    private OffsetDateTime loggedAt;
}
