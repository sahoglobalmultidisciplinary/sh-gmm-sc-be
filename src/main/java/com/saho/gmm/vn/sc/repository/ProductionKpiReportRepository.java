package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ProductionKpiReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductionKpiReportRepository extends JpaRepository<ProductionKpiReport, String> {
}
