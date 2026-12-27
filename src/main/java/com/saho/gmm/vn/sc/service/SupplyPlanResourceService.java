package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SupplyPlanResource;

import java.util.List;
import java.util.Optional;

public interface SupplyPlanResourceService {

    List<SupplyPlanResource> findAll();

    Optional<SupplyPlanResource> findById(String id);

    SupplyPlanResource create(SupplyPlanResource entity);

    SupplyPlanResource update(String id, SupplyPlanResource entity);

    void deleteById(String id);
}
