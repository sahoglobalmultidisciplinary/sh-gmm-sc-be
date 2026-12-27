package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.WorkOrder;

import java.util.List;
import java.util.Optional;

public interface WorkOrderService {

    List<WorkOrder> findAll();

    Optional<WorkOrder> findById(String id);

    WorkOrder create(WorkOrder entity);

    WorkOrder update(String id, WorkOrder entity);

    void deleteById(String id);
}
