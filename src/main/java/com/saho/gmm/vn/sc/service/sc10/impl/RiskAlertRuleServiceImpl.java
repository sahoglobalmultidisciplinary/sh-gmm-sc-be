package com.saho.gmm.vn.sc.service.sc10.impl;

import com.saho.gmm.vn.sc.service.sc10.RiskAlertRuleService;
import com.saho.gmm.vn.sc.repository.entity.sc10.RiskAlertRule;
import com.saho.gmm.vn.sc.repository.sc10.RiskAlertRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RiskAlertRuleServiceImpl implements RiskAlertRuleService {

    private final RiskAlertRuleRepository riskAlertRuleRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RiskAlertRule> findAll() {
        return riskAlertRuleRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RiskAlertRule> findById(String id) {
        return riskAlertRuleRepository.findById(id);
    }

    @Override
    public RiskAlertRule create(RiskAlertRule entity) {
        return riskAlertRuleRepository.save(entity);
    }

    @Override
    public RiskAlertRule update(String id, RiskAlertRule entity) {
        return riskAlertRuleRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        riskAlertRuleRepository.deleteById(id);
    }
}
