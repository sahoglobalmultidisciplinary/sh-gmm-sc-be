package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.WorkOrderStageProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkOrderStageProgressRepository extends JpaRepository<WorkOrderStageProgress, String> {
}
