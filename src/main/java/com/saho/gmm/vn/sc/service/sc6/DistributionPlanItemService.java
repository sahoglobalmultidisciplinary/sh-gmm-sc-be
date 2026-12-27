package com.saho.gmm.vn.sc.service.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.DistributionPlanItem;

import java.util.List;
import java.util.Optional;

public interface DistributionPlanItemService {

    List<DistributionPlanItem> findAll();

    Optional<DistributionPlanItem> findById(String id);

    DistributionPlanItem create(DistributionPlanItem entity);

    DistributionPlanItem update(String id, DistributionPlanItem entity);

    void deleteById(String id);
}
