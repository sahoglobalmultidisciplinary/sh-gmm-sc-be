package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.ForecastEvaluation;

import java.util.List;
import java.util.Optional;

public interface ForecastEvaluationService {

    List<ForecastEvaluation> findAll();

    Optional<ForecastEvaluation> findById(String id);

    ForecastEvaluation create(ForecastEvaluation entity);

    ForecastEvaluation update(String id, ForecastEvaluation entity);

    void deleteById(String id);
}
