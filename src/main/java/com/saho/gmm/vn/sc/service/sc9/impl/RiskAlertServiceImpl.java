package com.saho.gmm.vn.sc.service.sc9.impl;

import com.saho.gmm.vn.sc.service.sc9.RiskAlertService;
import com.saho.gmm.vn.sc.repository.entity.sc9.RiskAlert;
import com.saho.gmm.vn.sc.repository.sc9.RiskAlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RiskAlertServiceImpl implements RiskAlertService {

    private final RiskAlertRepository riskAlertRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RiskAlert> findAll() {
        return riskAlertRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RiskAlert> findById(String id) {
        return riskAlertRepository.findById(id);
    }

    @Override
    public RiskAlert create(RiskAlert entity) {
        return riskAlertRepository.save(entity);
    }

    @Override
    public RiskAlert update(String id, RiskAlert entity) {
        return riskAlertRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        riskAlertRepository.deleteById(id);
    }
}
