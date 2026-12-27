package com.saho.gmm.vn.sc.service.sc10.impl;

import com.saho.gmm.vn.sc.service.sc10.RiskMonitoringEventService;
import com.saho.gmm.vn.sc.repository.entity.sc10.RiskMonitoringEvent;
import com.saho.gmm.vn.sc.repository.sc10.RiskMonitoringEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RiskMonitoringEventServiceImpl implements RiskMonitoringEventService {

    private final RiskMonitoringEventRepository riskMonitoringEventRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RiskMonitoringEvent> findAll() {
        return riskMonitoringEventRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RiskMonitoringEvent> findById(String id) {
        return riskMonitoringEventRepository.findById(id);
    }

    @Override
    public RiskMonitoringEvent create(RiskMonitoringEvent entity) {
        return riskMonitoringEventRepository.save(entity);
    }

    @Override
    public RiskMonitoringEvent update(String id, RiskMonitoringEvent entity) {
        return riskMonitoringEventRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        riskMonitoringEventRepository.deleteById(id);
    }
}
