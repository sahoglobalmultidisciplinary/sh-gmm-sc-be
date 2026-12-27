package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.ProductionCapacityAnalysisService;
import com.saho.gmm.vn.sc.repository.entity.sc3.ProductionCapacityAnalysis;
import com.saho.gmm.vn.sc.repository.sc3.ProductionCapacityAnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductionCapacityAnalysisServiceImpl implements ProductionCapacityAnalysisService {

    private final ProductionCapacityAnalysisRepository productionCapacityAnalysisRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductionCapacityAnalysis> findAll() {
        return productionCapacityAnalysisRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductionCapacityAnalysis> findById(String id) {
        return productionCapacityAnalysisRepository.findById(id);
    }

    @Override
    public ProductionCapacityAnalysis create(ProductionCapacityAnalysis entity) {
        return productionCapacityAnalysisRepository.save(entity);
    }

    @Override
    public ProductionCapacityAnalysis update(String id, ProductionCapacityAnalysis entity) {
        return productionCapacityAnalysisRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        productionCapacityAnalysisRepository.deleteById(id);
    }
}
