package com.saho.gmm.vn.sc.service.sc6.impl;

import com.saho.gmm.vn.sc.service.sc6.DeliveryRecordService;
import com.saho.gmm.vn.sc.repository.entity.sc6.DeliveryRecord;
import com.saho.gmm.vn.sc.repository.sc6.DeliveryRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryRecordServiceImpl implements DeliveryRecordService {

    private final DeliveryRecordRepository deliveryRecordRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryRecord> findAll() {
        return deliveryRecordRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DeliveryRecord> findById(String id) {
        return deliveryRecordRepository.findById(id);
    }

    @Override
    public DeliveryRecord create(DeliveryRecord entity) {
        return deliveryRecordRepository.save(entity);
    }

    @Override
    public DeliveryRecord update(String id, DeliveryRecord entity) {
        return deliveryRecordRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        deliveryRecordRepository.deleteById(id);
    }
}
