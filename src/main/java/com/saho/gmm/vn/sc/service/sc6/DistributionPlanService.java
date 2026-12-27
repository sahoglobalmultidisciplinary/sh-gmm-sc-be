package com.saho.gmm.vn.sc.service.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.DistributionPlan;

import java.util.List;
import java.util.Optional;

public interface DistributionPlanService {

    List<DistributionPlan> findAll();

    Optional<DistributionPlan> findById(String id);

    DistributionPlan create(DistributionPlan entity);

    DistributionPlan update(String id, DistributionPlan entity);

    void deleteById(String id);
}
