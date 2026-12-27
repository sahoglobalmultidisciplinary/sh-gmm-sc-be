package com.saho.gmm.vn.sc.service.sc8.impl;

import com.saho.gmm.vn.sc.service.sc8.PartnerPerformanceEvaluationService;
import com.saho.gmm.vn.sc.repository.entity.sc8.PartnerPerformanceEvaluation;
import com.saho.gmm.vn.sc.repository.sc8.PartnerPerformanceEvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PartnerPerformanceEvaluationServiceImpl implements PartnerPerformanceEvaluationService {

    private final PartnerPerformanceEvaluationRepository partnerPerformanceEvaluationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PartnerPerformanceEvaluation> findAll() {
        return partnerPerformanceEvaluationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PartnerPerformanceEvaluation> findById(String id) {
        return partnerPerformanceEvaluationRepository.findById(id);
    }

    @Override
    public PartnerPerformanceEvaluation create(PartnerPerformanceEvaluation entity) {
        return partnerPerformanceEvaluationRepository.save(entity);
    }

    @Override
    public PartnerPerformanceEvaluation update(String id, PartnerPerformanceEvaluation entity) {
        return partnerPerformanceEvaluationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        partnerPerformanceEvaluationRepository.deleteById(id);
    }
}
