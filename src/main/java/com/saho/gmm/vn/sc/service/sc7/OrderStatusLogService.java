package com.saho.gmm.vn.sc.service.sc7;

import com.saho.gmm.vn.sc.repository.entity.sc7.OrderStatusLog;

import java.util.List;
import java.util.Optional;

public interface OrderStatusLogService {

    List<OrderStatusLog> findAll();

    Optional<OrderStatusLog> findById(String id);

    OrderStatusLog create(OrderStatusLog entity);

    OrderStatusLog update(String id, OrderStatusLog entity);

    void deleteById(String id);
}
