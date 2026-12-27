package com.saho.gmm.vn.sc.service.sc7;

import com.saho.gmm.vn.sc.repository.entity.sc7.OrderSyncLog;

import java.util.List;
import java.util.Optional;

public interface OrderSyncLogService {

    List<OrderSyncLog> findAll();

    Optional<OrderSyncLog> findById(String id);

    OrderSyncLog create(OrderSyncLog entity);

    OrderSyncLog update(String id, OrderSyncLog entity);

    void deleteById(String id);
}
