package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.ProductionDistributionPlan;

import java.util.List;
import java.util.Optional;

public interface ProductionDistributionPlanService {

    List<ProductionDistributionPlan> findAll();

    Optional<ProductionDistributionPlan> findById(String id);

    ProductionDistributionPlan create(ProductionDistributionPlan entity);

    ProductionDistributionPlan update(String id, ProductionDistributionPlan entity);

    void deleteById(String id);
}
