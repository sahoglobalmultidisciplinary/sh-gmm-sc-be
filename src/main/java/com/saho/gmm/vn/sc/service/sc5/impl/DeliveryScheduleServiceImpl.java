package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.DeliveryScheduleService;
import com.saho.gmm.vn.sc.repository.entity.sc5.DeliverySchedule;
import com.saho.gmm.vn.sc.repository.sc5.DeliveryScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryScheduleServiceImpl implements DeliveryScheduleService {

    private final DeliveryScheduleRepository deliveryScheduleRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DeliverySchedule> findAll() {
        return deliveryScheduleRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DeliverySchedule> findById(String id) {
        return deliveryScheduleRepository.findById(id);
    }

    @Override
    public DeliverySchedule create(DeliverySchedule entity) {
        return deliveryScheduleRepository.save(entity);
    }

    @Override
    public DeliverySchedule update(String id, DeliverySchedule entity) {
        return deliveryScheduleRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        deliveryScheduleRepository.deleteById(id);
    }
}
