package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.SupplierPerformanceEvaluation;

import java.util.List;
import java.util.Optional;

public interface SupplierPerformanceEvaluationService {

    List<SupplierPerformanceEvaluation> findAll();

    Optional<SupplierPerformanceEvaluation> findById(String id);

    SupplierPerformanceEvaluation create(SupplierPerformanceEvaluation entity);

    SupplierPerformanceEvaluation update(String id, SupplierPerformanceEvaluation entity);

    void deleteById(String id);
}
