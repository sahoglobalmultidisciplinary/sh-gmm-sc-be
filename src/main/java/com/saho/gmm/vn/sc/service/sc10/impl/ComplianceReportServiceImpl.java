package com.saho.gmm.vn.sc.service.sc10.impl;

import com.saho.gmm.vn.sc.service.sc10.ComplianceReportService;
import com.saho.gmm.vn.sc.repository.entity.sc10.ComplianceReport;
import com.saho.gmm.vn.sc.repository.sc10.ComplianceReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ComplianceReportServiceImpl implements ComplianceReportService {

    private final ComplianceReportRepository complianceReportRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceReport> findAll() {
        return complianceReportRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ComplianceReport> findById(String id) {
        return complianceReportRepository.findById(id);
    }

    @Override
    public ComplianceReport create(ComplianceReport entity) {
        return complianceReportRepository.save(entity);
    }

    @Override
    public ComplianceReport update(String id, ComplianceReport entity) {
        return complianceReportRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        complianceReportRepository.deleteById(id);
    }
}
