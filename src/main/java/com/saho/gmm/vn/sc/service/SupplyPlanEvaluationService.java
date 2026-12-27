package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SupplyPlanEvaluation;

import java.util.List;
import java.util.Optional;

public interface SupplyPlanEvaluationService {

    List<SupplyPlanEvaluation> findAll();

    Optional<SupplyPlanEvaluation> findById(String id);

    SupplyPlanEvaluation create(SupplyPlanEvaluation entity);

    SupplyPlanEvaluation update(String id, SupplyPlanEvaluation entity);

    void deleteById(String id);
}
