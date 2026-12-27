package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.PriceComparisonReportService;
import com.saho.gmm.vn.sc.repository.entity.PriceComparisonReport;
import com.saho.gmm.vn.sc.repository.PriceComparisonReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PriceComparisonReportServiceImpl implements PriceComparisonReportService {

    private final PriceComparisonReportRepository priceComparisonReportRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PriceComparisonReport> findAll() {
        return priceComparisonReportRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PriceComparisonReport> findById(String id) {
        return priceComparisonReportRepository.findById(id);
    }

    @Override
    public PriceComparisonReport create(PriceComparisonReport entity) {
        return priceComparisonReportRepository.save(entity);
    }

    @Override
    public PriceComparisonReport update(String id, PriceComparisonReport entity) {
        return priceComparisonReportRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        priceComparisonReportRepository.deleteById(id);
    }
}
