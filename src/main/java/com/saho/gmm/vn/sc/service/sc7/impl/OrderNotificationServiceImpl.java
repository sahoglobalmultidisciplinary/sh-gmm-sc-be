package com.saho.gmm.vn.sc.service.sc7.impl;

import com.saho.gmm.vn.sc.service.sc7.OrderNotificationService;
import com.saho.gmm.vn.sc.repository.entity.sc7.OrderNotification;
import com.saho.gmm.vn.sc.repository.sc7.OrderNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderNotificationServiceImpl implements OrderNotificationService {

    private final OrderNotificationRepository orderNotificationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<OrderNotification> findAll() {
        return orderNotificationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OrderNotification> findById(String id) {
        return orderNotificationRepository.findById(id);
    }

    @Override
    public OrderNotification create(OrderNotification entity) {
        return orderNotificationRepository.save(entity);
    }

    @Override
    public OrderNotification update(String id, OrderNotification entity) {
        return orderNotificationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        orderNotificationRepository.deleteById(id);
    }
}
