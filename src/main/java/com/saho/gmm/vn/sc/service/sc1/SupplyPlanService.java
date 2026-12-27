package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.SupplyPlan;

import java.util.List;
import java.util.Optional;

public interface SupplyPlanService {

    List<SupplyPlan> findAll();

    Optional<SupplyPlan> findById(String id);

    SupplyPlan create(SupplyPlan entity);

    SupplyPlan update(String id, SupplyPlan entity);

    void deleteById(String id);
}
