package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.ContingencyPlanAction;

import java.util.List;
import java.util.Optional;

public interface ContingencyPlanActionService {

    List<ContingencyPlanAction> findAll();

    Optional<ContingencyPlanAction> findById(String id);

    ContingencyPlanAction create(ContingencyPlanAction entity);

    ContingencyPlanAction update(String id, ContingencyPlanAction entity);

    void deleteById(String id);
}
