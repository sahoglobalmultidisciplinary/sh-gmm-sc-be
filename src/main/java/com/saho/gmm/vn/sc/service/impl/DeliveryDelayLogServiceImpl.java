package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.DeliveryDelayLogService;
import com.saho.gmm.vn.sc.repository.entity.DeliveryDelayLog;
import com.saho.gmm.vn.sc.repository.DeliveryDelayLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryDelayLogServiceImpl implements DeliveryDelayLogService {

    private final DeliveryDelayLogRepository deliveryDelayLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryDelayLog> findAll() {
        return deliveryDelayLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DeliveryDelayLog> findById(String id) {
        return deliveryDelayLogRepository.findById(id);
    }

    @Override
    public DeliveryDelayLog create(DeliveryDelayLog entity) {
        return deliveryDelayLogRepository.save(entity);
    }

    @Override
    public DeliveryDelayLog update(String id, DeliveryDelayLog entity) {
        return deliveryDelayLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        deliveryDelayLogRepository.deleteById(id);
    }
}
