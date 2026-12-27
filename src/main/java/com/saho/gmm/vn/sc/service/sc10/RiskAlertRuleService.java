package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.RiskAlertRule;

import java.util.List;
import java.util.Optional;

public interface RiskAlertRuleService {

    List<RiskAlertRule> findAll();

    Optional<RiskAlertRule> findById(String id);

    RiskAlertRule create(RiskAlertRule entity);

    RiskAlertRule update(String id, RiskAlertRule entity);

    void deleteById(String id);
}
