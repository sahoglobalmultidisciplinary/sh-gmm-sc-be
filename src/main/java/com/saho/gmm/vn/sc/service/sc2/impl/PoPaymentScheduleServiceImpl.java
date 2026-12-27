package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.PoPaymentScheduleService;
import com.saho.gmm.vn.sc.repository.entity.sc2.PoPaymentSchedule;
import com.saho.gmm.vn.sc.repository.sc2.PoPaymentScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PoPaymentScheduleServiceImpl implements PoPaymentScheduleService {

    private final PoPaymentScheduleRepository poPaymentScheduleRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PoPaymentSchedule> findAll() {
        return poPaymentScheduleRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PoPaymentSchedule> findById(String id) {
        return poPaymentScheduleRepository.findById(id);
    }

    @Override
    public PoPaymentSchedule create(PoPaymentSchedule entity) {
        return poPaymentScheduleRepository.save(entity);
    }

    @Override
    public PoPaymentSchedule update(String id, PoPaymentSchedule entity) {
        return poPaymentScheduleRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        poPaymentScheduleRepository.deleteById(id);
    }
}
