package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.CarrierPerformanceEvaluationService;
import com.saho.gmm.vn.sc.repository.entity.sc5.CarrierPerformanceEvaluation;
import com.saho.gmm.vn.sc.repository.sc5.CarrierPerformanceEvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CarrierPerformanceEvaluationServiceImpl implements CarrierPerformanceEvaluationService {

    private final CarrierPerformanceEvaluationRepository carrierPerformanceEvaluationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CarrierPerformanceEvaluation> findAll() {
        return carrierPerformanceEvaluationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CarrierPerformanceEvaluation> findById(String id) {
        return carrierPerformanceEvaluationRepository.findById(id);
    }

    @Override
    public CarrierPerformanceEvaluation create(CarrierPerformanceEvaluation entity) {
        return carrierPerformanceEvaluationRepository.save(entity);
    }

    @Override
    public CarrierPerformanceEvaluation update(String id, CarrierPerformanceEvaluation entity) {
        return carrierPerformanceEvaluationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        carrierPerformanceEvaluationRepository.deleteById(id);
    }
}
