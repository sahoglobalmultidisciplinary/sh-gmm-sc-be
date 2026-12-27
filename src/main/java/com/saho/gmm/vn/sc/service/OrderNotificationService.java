package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.OrderNotification;

import java.util.List;
import java.util.Optional;

public interface OrderNotificationService {

    List<OrderNotification> findAll();

    Optional<OrderNotification> findById(String id);

    OrderNotification create(OrderNotification entity);

    OrderNotification update(String id, OrderNotification entity);

    void deleteById(String id);
}
