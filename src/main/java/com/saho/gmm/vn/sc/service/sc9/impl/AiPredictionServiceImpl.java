package com.saho.gmm.vn.sc.service.sc9.impl;

import com.saho.gmm.vn.sc.service.sc9.AiPredictionService;
import com.saho.gmm.vn.sc.repository.entity.sc9.AiPrediction;
import com.saho.gmm.vn.sc.repository.sc9.AiPredictionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class AiPredictionServiceImpl implements AiPredictionService {

    private final AiPredictionRepository aiPredictionRepository;

    @Override
    @Transactional(readOnly = true)
    public List<AiPrediction> findAll() {
        return aiPredictionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AiPrediction> findById(String id) {
        return aiPredictionRepository.findById(id);
    }

    @Override
    public AiPrediction create(AiPrediction entity) {
        return aiPredictionRepository.save(entity);
    }

    @Override
    public AiPrediction update(String id, AiPrediction entity) {
        return aiPredictionRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        aiPredictionRepository.deleteById(id);
    }
}
