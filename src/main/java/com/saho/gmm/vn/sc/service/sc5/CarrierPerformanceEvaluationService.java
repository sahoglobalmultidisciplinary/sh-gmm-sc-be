package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.CarrierPerformanceEvaluation;

import java.util.List;
import java.util.Optional;

public interface CarrierPerformanceEvaluationService {

    List<CarrierPerformanceEvaluation> findAll();

    Optional<CarrierPerformanceEvaluation> findById(String id);

    CarrierPerformanceEvaluation create(CarrierPerformanceEvaluation entity);

    CarrierPerformanceEvaluation update(String id, CarrierPerformanceEvaluation entity);

    void deleteById(String id);
}
