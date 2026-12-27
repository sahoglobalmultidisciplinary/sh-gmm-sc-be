package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.SupplyPlanEvaluationService;
import com.saho.gmm.vn.sc.repository.entity.sc1.SupplyPlanEvaluation;
import com.saho.gmm.vn.sc.repository.sc1.SupplyPlanEvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplyPlanEvaluationServiceImpl implements SupplyPlanEvaluationService {

    private final SupplyPlanEvaluationRepository supplyPlanEvaluationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplyPlanEvaluation> findAll() {
        return supplyPlanEvaluationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplyPlanEvaluation> findById(String id) {
        return supplyPlanEvaluationRepository.findById(id);
    }

    @Override
    public SupplyPlanEvaluation create(SupplyPlanEvaluation entity) {
        return supplyPlanEvaluationRepository.save(entity);
    }

    @Override
    public SupplyPlanEvaluation update(String id, SupplyPlanEvaluation entity) {
        return supplyPlanEvaluationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplyPlanEvaluationRepository.deleteById(id);
    }
}
