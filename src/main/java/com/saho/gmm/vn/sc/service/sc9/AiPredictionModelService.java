package com.saho.gmm.vn.sc.service.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.AiPredictionModel;

import java.util.List;
import java.util.Optional;

public interface AiPredictionModelService {

    List<AiPredictionModel> findAll();

    Optional<AiPredictionModel> findById(String id);

    AiPredictionModel create(AiPredictionModel entity);

    AiPredictionModel update(String id, AiPredictionModel entity);

    void deleteById(String id);
}
