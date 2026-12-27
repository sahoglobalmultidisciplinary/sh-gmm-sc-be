package com.saho.gmm.vn.sc.service.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.OptimizationRecommendation;

import java.util.List;
import java.util.Optional;

public interface OptimizationRecommendationService {

    List<OptimizationRecommendation> findAll();

    Optional<OptimizationRecommendation> findById(String id);

    OptimizationRecommendation create(OptimizationRecommendation entity);

    OptimizationRecommendation update(String id, OptimizationRecommendation entity);

    void deleteById(String id);
}
