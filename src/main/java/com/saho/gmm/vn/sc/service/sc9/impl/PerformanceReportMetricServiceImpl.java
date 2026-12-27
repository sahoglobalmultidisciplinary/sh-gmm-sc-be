package com.saho.gmm.vn.sc.service.sc9.impl;

import com.saho.gmm.vn.sc.service.sc9.PerformanceReportMetricService;
import com.saho.gmm.vn.sc.repository.entity.sc9.PerformanceReportMetric;
import com.saho.gmm.vn.sc.repository.sc9.PerformanceReportMetricRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PerformanceReportMetricServiceImpl implements PerformanceReportMetricService {

    private final PerformanceReportMetricRepository performanceReportMetricRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PerformanceReportMetric> findAll() {
        return performanceReportMetricRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PerformanceReportMetric> findById(String id) {
        return performanceReportMetricRepository.findById(id);
    }

    @Override
    public PerformanceReportMetric create(PerformanceReportMetric entity) {
        return performanceReportMetricRepository.save(entity);
    }

    @Override
    public PerformanceReportMetric update(String id, PerformanceReportMetric entity) {
        return performanceReportMetricRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        performanceReportMetricRepository.deleteById(id);
    }
}
