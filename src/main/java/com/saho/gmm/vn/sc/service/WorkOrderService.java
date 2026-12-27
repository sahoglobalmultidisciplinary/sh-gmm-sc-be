package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.WorkOrder;

import java.util.List;
import java.util.Optional;

public interface WorkOrderService {

    List<WorkOrder> findAll();

    Optional<WorkOrder> findById(String id);

    WorkOrder create(WorkOrder entity);

    WorkOrder update(String id, WorkOrder entity);

    void deleteById(String id);
}
