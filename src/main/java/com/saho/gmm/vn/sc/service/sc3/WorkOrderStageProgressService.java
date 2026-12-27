package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.WorkOrderStageProgress;

import java.util.List;
import java.util.Optional;

public interface WorkOrderStageProgressService {

    List<WorkOrderStageProgress> findAll();

    Optional<WorkOrderStageProgress> findById(String id);

    WorkOrderStageProgress create(WorkOrderStageProgress entity);

    WorkOrderStageProgress update(String id, WorkOrderStageProgress entity);

    void deleteById(String id);
}
