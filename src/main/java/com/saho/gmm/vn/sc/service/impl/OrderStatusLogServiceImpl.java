package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.OrderStatusLogService;
import com.saho.gmm.vn.sc.repository.entity.OrderStatusLog;
import com.saho.gmm.vn.sc.repository.OrderStatusLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderStatusLogServiceImpl implements OrderStatusLogService {

    private final OrderStatusLogRepository orderStatusLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<OrderStatusLog> findAll() {
        return orderStatusLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OrderStatusLog> findById(String id) {
        return orderStatusLogRepository.findById(id);
    }

    @Override
    public OrderStatusLog create(OrderStatusLog entity) {
        return orderStatusLogRepository.save(entity);
    }

    @Override
    public OrderStatusLog update(String id, OrderStatusLog entity) {
        return orderStatusLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        orderStatusLogRepository.deleteById(id);
    }
}
