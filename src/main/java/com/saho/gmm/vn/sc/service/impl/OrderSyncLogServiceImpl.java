package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.OrderSyncLogService;
import com.saho.gmm.vn.sc.repository.entity.OrderSyncLog;
import com.saho.gmm.vn.sc.repository.OrderSyncLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderSyncLogServiceImpl implements OrderSyncLogService {

    private final OrderSyncLogRepository orderSyncLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<OrderSyncLog> findAll() {
        return orderSyncLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OrderSyncLog> findById(String id) {
        return orderSyncLogRepository.findById(id);
    }

    @Override
    public OrderSyncLog create(OrderSyncLog entity) {
        return orderSyncLogRepository.save(entity);
    }

    @Override
    public OrderSyncLog update(String id, OrderSyncLog entity) {
        return orderSyncLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        orderSyncLogRepository.deleteById(id);
    }
}
