package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PerformanceReportMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerformanceReportMetricRepository extends JpaRepository<PerformanceReportMetric, String> {
}
