package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.SupplierCategoryMappingService;
import com.saho.gmm.vn.sc.repository.entity.sc2.SupplierCategoryMapping;
import com.saho.gmm.vn.sc.repository.sc2.SupplierCategoryMappingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierCategoryMappingServiceImpl implements SupplierCategoryMappingService {

    private final SupplierCategoryMappingRepository supplierCategoryMappingRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplierCategoryMapping> findAll() {
        return supplierCategoryMappingRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplierCategoryMapping> findById(String id) {
        return supplierCategoryMappingRepository.findById(id);
    }

    @Override
    public SupplierCategoryMapping create(SupplierCategoryMapping entity) {
        return supplierCategoryMappingRepository.save(entity);
    }

    @Override
    public SupplierCategoryMapping update(String id, SupplierCategoryMapping entity) {
        return supplierCategoryMappingRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplierCategoryMappingRepository.deleteById(id);
    }
}
