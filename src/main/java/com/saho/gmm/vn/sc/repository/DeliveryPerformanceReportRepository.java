package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DeliveryPerformanceReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryPerformanceReportRepository extends JpaRepository<DeliveryPerformanceReport, String> {
}
