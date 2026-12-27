package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.ProductionStageService;
import com.saho.gmm.vn.sc.repository.entity.sc3.ProductionStage;
import com.saho.gmm.vn.sc.repository.sc3.ProductionStageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductionStageServiceImpl implements ProductionStageService {

    private final ProductionStageRepository productionStageRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductionStage> findAll() {
        return productionStageRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductionStage> findById(String id) {
        return productionStageRepository.findById(id);
    }

    @Override
    public ProductionStage create(ProductionStage entity) {
        return productionStageRepository.save(entity);
    }

    @Override
    public ProductionStage update(String id, ProductionStage entity) {
        return productionStageRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        productionStageRepository.deleteById(id);
    }
}
