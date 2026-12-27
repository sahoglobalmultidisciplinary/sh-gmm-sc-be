package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ForecastEvaluation;

import java.util.List;
import java.util.Optional;

public interface ForecastEvaluationService {

    List<ForecastEvaluation> findAll();

    Optional<ForecastEvaluation> findById(String id);

    ForecastEvaluation create(ForecastEvaluation entity);

    ForecastEvaluation update(String id, ForecastEvaluation entity);

    void deleteById(String id);
}
