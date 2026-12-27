package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ForecastEvaluationService;
import com.saho.gmm.vn.sc.repository.entity.ForecastEvaluation;
import com.saho.gmm.vn.sc.repository.ForecastEvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ForecastEvaluationServiceImpl implements ForecastEvaluationService {

    private final ForecastEvaluationRepository forecastEvaluationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ForecastEvaluation> findAll() {
        return forecastEvaluationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ForecastEvaluation> findById(String id) {
        return forecastEvaluationRepository.findById(id);
    }

    @Override
    public ForecastEvaluation create(ForecastEvaluation entity) {
        return forecastEvaluationRepository.save(entity);
    }

    @Override
    public ForecastEvaluation update(String id, ForecastEvaluation entity) {
        return forecastEvaluationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        forecastEvaluationRepository.deleteById(id);
    }
}
