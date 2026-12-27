package com.saho.gmm.vn.sc.service.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.PerformanceReport;

import java.util.List;
import java.util.Optional;

public interface PerformanceReportService {

    List<PerformanceReport> findAll();

    Optional<PerformanceReport> findById(String id);

    PerformanceReport create(PerformanceReport entity);

    PerformanceReport update(String id, PerformanceReport entity);

    void deleteById(String id);
}
