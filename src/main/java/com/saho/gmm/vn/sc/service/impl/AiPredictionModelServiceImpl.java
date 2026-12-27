package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.AiPredictionModelService;
import com.saho.gmm.vn.sc.repository.entity.AiPredictionModel;
import com.saho.gmm.vn.sc.repository.AiPredictionModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class AiPredictionModelServiceImpl implements AiPredictionModelService {

    private final AiPredictionModelRepository aiPredictionModelRepository;

    @Override
    @Transactional(readOnly = true)
    public List<AiPredictionModel> findAll() {
        return aiPredictionModelRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AiPredictionModel> findById(String id) {
        return aiPredictionModelRepository.findById(id);
    }

    @Override
    public AiPredictionModel create(AiPredictionModel entity) {
        return aiPredictionModelRepository.save(entity);
    }

    @Override
    public AiPredictionModel update(String id, AiPredictionModel entity) {
        return aiPredictionModelRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        aiPredictionModelRepository.deleteById(id);
    }
}
