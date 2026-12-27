package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.ProductionPlanItemService;
import com.saho.gmm.vn.sc.repository.entity.sc3.ProductionPlanItem;
import com.saho.gmm.vn.sc.repository.sc3.ProductionPlanItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductionPlanItemServiceImpl implements ProductionPlanItemService {

    private final ProductionPlanItemRepository productionPlanItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductionPlanItem> findAll() {
        return productionPlanItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductionPlanItem> findById(String id) {
        return productionPlanItemRepository.findById(id);
    }

    @Override
    public ProductionPlanItem create(ProductionPlanItem entity) {
        return productionPlanItemRepository.save(entity);
    }

    @Override
    public ProductionPlanItem update(String id, ProductionPlanItem entity) {
        return productionPlanItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        productionPlanItemRepository.deleteById(id);
    }
}
