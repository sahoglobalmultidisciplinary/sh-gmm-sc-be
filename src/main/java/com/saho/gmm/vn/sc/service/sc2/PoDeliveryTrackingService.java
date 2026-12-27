package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.PoDeliveryTracking;

import java.util.List;
import java.util.Optional;

public interface PoDeliveryTrackingService {

    List<PoDeliveryTracking> findAll();

    Optional<PoDeliveryTracking> findById(String id);

    PoDeliveryTracking create(PoDeliveryTracking entity);

    PoDeliveryTracking update(String id, PoDeliveryTracking entity);

    void deleteById(String id);
}
