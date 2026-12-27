package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.SupplyPlanService;
import com.saho.gmm.vn.sc.repository.entity.sc1.SupplyPlan;
import com.saho.gmm.vn.sc.repository.sc1.SupplyPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplyPlanServiceImpl implements SupplyPlanService {

    private final SupplyPlanRepository supplyPlanRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplyPlan> findAll() {
        return supplyPlanRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplyPlan> findById(String id) {
        return supplyPlanRepository.findById(id);
    }

    @Override
    public SupplyPlan create(SupplyPlan entity) {
        return supplyPlanRepository.save(entity);
    }

    @Override
    public SupplyPlan update(String id, SupplyPlan entity) {
        return supplyPlanRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplyPlanRepository.deleteById(id);
    }
}
