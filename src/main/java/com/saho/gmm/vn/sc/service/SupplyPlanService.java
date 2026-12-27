package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SupplyPlan;

import java.util.List;
import java.util.Optional;

public interface SupplyPlanService {

    List<SupplyPlan> findAll();

    Optional<SupplyPlan> findById(String id);

    SupplyPlan create(SupplyPlan entity);

    SupplyPlan update(String id, SupplyPlan entity);

    void deleteById(String id);
}
