package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.DeliveryRouteStop;

import java.util.List;
import java.util.Optional;

public interface DeliveryRouteStopService {

    List<DeliveryRouteStop> findAll();

    Optional<DeliveryRouteStop> findById(String id);

    DeliveryRouteStop create(DeliveryRouteStop entity);

    DeliveryRouteStop update(String id, DeliveryRouteStop entity);

    void deleteById(String id);
}
