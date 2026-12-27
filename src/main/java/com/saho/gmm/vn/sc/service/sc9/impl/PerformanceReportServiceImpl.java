package com.saho.gmm.vn.sc.service.sc9.impl;

import com.saho.gmm.vn.sc.service.sc9.PerformanceReportService;
import com.saho.gmm.vn.sc.repository.entity.sc9.PerformanceReport;
import com.saho.gmm.vn.sc.repository.sc9.PerformanceReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PerformanceReportServiceImpl implements PerformanceReportService {

    private final PerformanceReportRepository performanceReportRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PerformanceReport> findAll() {
        return performanceReportRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PerformanceReport> findById(String id) {
        return performanceReportRepository.findById(id);
    }

    @Override
    public PerformanceReport create(PerformanceReport entity) {
        return performanceReportRepository.save(entity);
    }

    @Override
    public PerformanceReport update(String id, PerformanceReport entity) {
        return performanceReportRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        performanceReportRepository.deleteById(id);
    }
}
