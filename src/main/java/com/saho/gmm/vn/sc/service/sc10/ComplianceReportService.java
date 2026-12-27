package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.ComplianceReport;

import java.util.List;
import java.util.Optional;

public interface ComplianceReportService {

    List<ComplianceReport> findAll();

    Optional<ComplianceReport> findById(String id);

    ComplianceReport create(ComplianceReport entity);

    ComplianceReport update(String id, ComplianceReport entity);

    void deleteById(String id);
}
