package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.CostComparisonReportService;
import com.saho.gmm.vn.sc.repository.entity.CostComparisonReport;
import com.saho.gmm.vn.sc.repository.CostComparisonReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CostComparisonReportServiceImpl implements CostComparisonReportService {

    private final CostComparisonReportRepository costComparisonReportRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CostComparisonReport> findAll() {
        return costComparisonReportRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CostComparisonReport> findById(String id) {
        return costComparisonReportRepository.findById(id);
    }

    @Override
    public CostComparisonReport create(CostComparisonReport entity) {
        return costComparisonReportRepository.save(entity);
    }

    @Override
    public CostComparisonReport update(String id, CostComparisonReport entity) {
        return costComparisonReportRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        costComparisonReportRepository.deleteById(id);
    }
}
