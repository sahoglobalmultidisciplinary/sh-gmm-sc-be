package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.ProductionDistributionPlanService;
import com.saho.gmm.vn.sc.repository.entity.sc1.ProductionDistributionPlan;
import com.saho.gmm.vn.sc.repository.sc1.ProductionDistributionPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductionDistributionPlanServiceImpl implements ProductionDistributionPlanService {

    private final ProductionDistributionPlanRepository productionDistributionPlanRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductionDistributionPlan> findAll() {
        return productionDistributionPlanRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductionDistributionPlan> findById(String id) {
        return productionDistributionPlanRepository.findById(id);
    }

    @Override
    public ProductionDistributionPlan create(ProductionDistributionPlan entity) {
        return productionDistributionPlanRepository.save(entity);
    }

    @Override
    public ProductionDistributionPlan update(String id, ProductionDistributionPlan entity) {
        return productionDistributionPlanRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        productionDistributionPlanRepository.deleteById(id);
    }
}
