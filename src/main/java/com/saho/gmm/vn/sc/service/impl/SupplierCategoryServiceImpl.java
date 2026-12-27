package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.SupplierCategoryService;
import com.saho.gmm.vn.sc.repository.entity.SupplierCategory;
import com.saho.gmm.vn.sc.repository.SupplierCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierCategoryServiceImpl implements SupplierCategoryService {

    private final SupplierCategoryRepository supplierCategoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplierCategory> findAll() {
        return supplierCategoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplierCategory> findById(String id) {
        return supplierCategoryRepository.findById(id);
    }

    @Override
    public SupplierCategory create(SupplierCategory entity) {
        return supplierCategoryRepository.save(entity);
    }

    @Override
    public SupplierCategory update(String id, SupplierCategory entity) {
        return supplierCategoryRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplierCategoryRepository.deleteById(id);
    }
}
