package com.saho.gmm.vn.sc.service.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.RiskAlert;

import java.util.List;
import java.util.Optional;

public interface RiskAlertService {

    List<RiskAlert> findAll();

    Optional<RiskAlert> findById(String id);

    RiskAlert create(RiskAlert entity);

    RiskAlert update(String id, RiskAlert entity);

    void deleteById(String id);
}
