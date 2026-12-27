package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.SupplyPlanItem;

import java.util.List;
import java.util.Optional;

public interface SupplyPlanItemService {

    List<SupplyPlanItem> findAll();

    Optional<SupplyPlanItem> findById(String id);

    SupplyPlanItem create(SupplyPlanItem entity);

    SupplyPlanItem update(String id, SupplyPlanItem entity);

    void deleteById(String id);
}
