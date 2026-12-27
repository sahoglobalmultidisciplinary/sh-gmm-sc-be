package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ProductionKpiReportService;
import com.saho.gmm.vn.sc.repository.entity.ProductionKpiReport;
import com.saho.gmm.vn.sc.repository.ProductionKpiReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductionKpiReportServiceImpl implements ProductionKpiReportService {

    private final ProductionKpiReportRepository productionKpiReportRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductionKpiReport> findAll() {
        return productionKpiReportRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductionKpiReport> findById(String id) {
        return productionKpiReportRepository.findById(id);
    }

    @Override
    public ProductionKpiReport create(ProductionKpiReport entity) {
        return productionKpiReportRepository.save(entity);
    }

    @Override
    public ProductionKpiReport update(String id, ProductionKpiReport entity) {
        return productionKpiReportRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        productionKpiReportRepository.deleteById(id);
    }
}
