package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.OptimizationRecommendationService;
import com.saho.gmm.vn.sc.repository.entity.OptimizationRecommendation;
import com.saho.gmm.vn.sc.repository.OptimizationRecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OptimizationRecommendationServiceImpl implements OptimizationRecommendationService {

    private final OptimizationRecommendationRepository optimizationRecommendationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<OptimizationRecommendation> findAll() {
        return optimizationRecommendationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OptimizationRecommendation> findById(String id) {
        return optimizationRecommendationRepository.findById(id);
    }

    @Override
    public OptimizationRecommendation create(OptimizationRecommendation entity) {
        return optimizationRecommendationRepository.save(entity);
    }

    @Override
    public OptimizationRecommendation update(String id, OptimizationRecommendation entity) {
        return optimizationRecommendationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        optimizationRecommendationRepository.deleteById(id);
    }
}
