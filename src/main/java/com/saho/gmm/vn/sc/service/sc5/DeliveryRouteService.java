package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.DeliveryRoute;

import java.util.List;
import java.util.Optional;

public interface DeliveryRouteService {

    List<DeliveryRoute> findAll();

    Optional<DeliveryRoute> findById(String id);

    DeliveryRoute create(DeliveryRoute entity);

    DeliveryRoute update(String id, DeliveryRoute entity);

    void deleteById(String id);
}
