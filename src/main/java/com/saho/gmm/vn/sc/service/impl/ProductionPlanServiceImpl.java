package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ProductionPlanService;
import com.saho.gmm.vn.sc.repository.entity.ProductionPlan;
import com.saho.gmm.vn.sc.repository.ProductionPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductionPlanServiceImpl implements ProductionPlanService {

    private final ProductionPlanRepository productionPlanRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductionPlan> findAll() {
        return productionPlanRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductionPlan> findById(String id) {
        return productionPlanRepository.findById(id);
    }

    @Override
    public ProductionPlan create(ProductionPlan entity) {
        return productionPlanRepository.save(entity);
    }

    @Override
    public ProductionPlan update(String id, ProductionPlan entity) {
        return productionPlanRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        productionPlanRepository.deleteById(id);
    }
}
