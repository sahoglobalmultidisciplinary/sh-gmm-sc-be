package com.saho.gmm.vn.sc.service.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.AiPrediction;

import java.util.List;
import java.util.Optional;

public interface AiPredictionService {

    List<AiPrediction> findAll();

    Optional<AiPrediction> findById(String id);

    AiPrediction create(AiPrediction entity);

    AiPrediction update(String id, AiPrediction entity);

    void deleteById(String id);
}
