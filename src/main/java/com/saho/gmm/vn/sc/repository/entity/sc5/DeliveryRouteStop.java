package com.saho.gmm.vn.sc.repository.entity.sc5;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "delivery_route_stops")
@Getter
@Setter
public class DeliveryRouteStop extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "route_id", length = 36)
    private String routeId;

    @Column(name = "stop_order")
    private Short stopOrder;

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    @Column(name = "latitude", precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "estimated_arrival")
    private OffsetDateTime estimatedArrival;

    @Column(name = "actual_arrival")
    private OffsetDateTime actualArrival;

    @Column(name = "status", length = 50)
    private String status;
}
