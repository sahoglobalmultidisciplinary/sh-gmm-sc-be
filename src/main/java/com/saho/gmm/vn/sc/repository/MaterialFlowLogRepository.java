package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.MaterialFlowLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaterialFlowLogRepository extends JpaRepository<MaterialFlowLog, String> {
}
