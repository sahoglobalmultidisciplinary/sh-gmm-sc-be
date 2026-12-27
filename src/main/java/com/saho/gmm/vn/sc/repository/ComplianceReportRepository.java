package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ComplianceReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplianceReportRepository extends JpaRepository<ComplianceReport, String> {
}
