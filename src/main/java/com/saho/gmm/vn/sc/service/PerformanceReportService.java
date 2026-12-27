package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.PerformanceReport;

import java.util.List;
import java.util.Optional;

public interface PerformanceReportService {

    List<PerformanceReport> findAll();

    Optional<PerformanceReport> findById(String id);

    PerformanceReport create(PerformanceReport entity);

    PerformanceReport update(String id, PerformanceReport entity);

    void deleteById(String id);
}
