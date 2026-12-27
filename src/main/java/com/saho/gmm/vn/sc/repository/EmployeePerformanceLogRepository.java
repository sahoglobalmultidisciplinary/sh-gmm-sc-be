package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.EmployeePerformanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeePerformanceLogRepository extends JpaRepository<EmployeePerformanceLog, String> {
}
