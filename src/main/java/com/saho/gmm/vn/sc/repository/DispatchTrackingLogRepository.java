package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DispatchTrackingLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DispatchTrackingLogRepository extends JpaRepository<DispatchTrackingLog, String> {
}
