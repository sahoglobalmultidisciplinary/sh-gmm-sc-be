package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.SupplierPerformanceEvaluationService;
import com.saho.gmm.vn.sc.repository.entity.SupplierPerformanceEvaluation;
import com.saho.gmm.vn.sc.repository.SupplierPerformanceEvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierPerformanceEvaluationServiceImpl implements SupplierPerformanceEvaluationService {

    private final SupplierPerformanceEvaluationRepository supplierPerformanceEvaluationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplierPerformanceEvaluation> findAll() {
        return supplierPerformanceEvaluationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplierPerformanceEvaluation> findById(String id) {
        return supplierPerformanceEvaluationRepository.findById(id);
    }

    @Override
    public SupplierPerformanceEvaluation create(SupplierPerformanceEvaluation entity) {
        return supplierPerformanceEvaluationRepository.save(entity);
    }

    @Override
    public SupplierPerformanceEvaluation update(String id, SupplierPerformanceEvaluation entity) {
        return supplierPerformanceEvaluationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplierPerformanceEvaluationRepository.deleteById(id);
    }
}
