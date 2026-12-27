package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.PerformanceReportMetric;

import java.util.List;
import java.util.Optional;

public interface PerformanceReportMetricService {

    List<PerformanceReportMetric> findAll();

    Optional<PerformanceReportMetric> findById(String id);

    PerformanceReportMetric create(PerformanceReportMetric entity);

    PerformanceReportMetric update(String id, PerformanceReportMetric entity);

    void deleteById(String id);
}
