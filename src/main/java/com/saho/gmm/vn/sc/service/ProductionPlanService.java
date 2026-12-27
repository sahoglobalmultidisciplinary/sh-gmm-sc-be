package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ProductionPlan;

import java.util.List;
import java.util.Optional;

public interface ProductionPlanService {

    List<ProductionPlan> findAll();

    Optional<ProductionPlan> findById(String id);

    ProductionPlan create(ProductionPlan entity);

    ProductionPlan update(String id, ProductionPlan entity);

    void deleteById(String id);
}
