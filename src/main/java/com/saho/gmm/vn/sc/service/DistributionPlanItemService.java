package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.DistributionPlanItem;

import java.util.List;
import java.util.Optional;

public interface DistributionPlanItemService {

    List<DistributionPlanItem> findAll();

    Optional<DistributionPlanItem> findById(String id);

    DistributionPlanItem create(DistributionPlanItem entity);

    DistributionPlanItem update(String id, DistributionPlanItem entity);

    void deleteById(String id);
}
