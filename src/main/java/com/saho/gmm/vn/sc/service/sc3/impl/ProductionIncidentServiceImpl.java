package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.ProductionIncidentService;
import com.saho.gmm.vn.sc.repository.entity.sc3.ProductionIncident;
import com.saho.gmm.vn.sc.repository.sc3.ProductionIncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductionIncidentServiceImpl implements ProductionIncidentService {

    private final ProductionIncidentRepository productionIncidentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductionIncident> findAll() {
        return productionIncidentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductionIncident> findById(String id) {
        return productionIncidentRepository.findById(id);
    }

    @Override
    public ProductionIncident create(ProductionIncident entity) {
        return productionIncidentRepository.save(entity);
    }

    @Override
    public ProductionIncident update(String id, ProductionIncident entity) {
        return productionIncidentRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        productionIncidentRepository.deleteById(id);
    }
}
