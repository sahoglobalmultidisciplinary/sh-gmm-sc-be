package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PriceComparisonReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PriceComparisonReportRepository extends JpaRepository<PriceComparisonReport, String> {
}
