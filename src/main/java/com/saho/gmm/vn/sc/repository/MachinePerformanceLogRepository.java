package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.MachinePerformanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MachinePerformanceLogRepository extends JpaRepository<MachinePerformanceLog, String> {
}
