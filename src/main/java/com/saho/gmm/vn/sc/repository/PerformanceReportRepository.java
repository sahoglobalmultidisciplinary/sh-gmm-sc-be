package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PerformanceReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerformanceReportRepository extends JpaRepository<PerformanceReport, String> {
}
