package com.saho.gmm.vn.sc.service.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.DeliveryDelayLog;

import java.util.List;
import java.util.Optional;

public interface DeliveryDelayLogService {

    List<DeliveryDelayLog> findAll();

    Optional<DeliveryDelayLog> findById(String id);

    DeliveryDelayLog create(DeliveryDelayLog entity);

    DeliveryDelayLog update(String id, DeliveryDelayLog entity);

    void deleteById(String id);
}
