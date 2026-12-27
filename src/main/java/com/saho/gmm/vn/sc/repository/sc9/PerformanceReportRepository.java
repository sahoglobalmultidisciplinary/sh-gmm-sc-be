package com.saho.gmm.vn.sc.repository.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.PerformanceReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerformanceReportRepository extends JpaRepository<PerformanceReport, String> {
}
