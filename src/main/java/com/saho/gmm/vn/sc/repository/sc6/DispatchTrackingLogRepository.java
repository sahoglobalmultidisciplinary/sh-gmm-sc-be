package com.saho.gmm.vn.sc.repository.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.DispatchTrackingLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DispatchTrackingLogRepository extends JpaRepository<DispatchTrackingLog, String> {
}
