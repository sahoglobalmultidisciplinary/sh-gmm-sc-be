package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.SupplierService;
import com.saho.gmm.vn.sc.repository.entity.sc2.Supplier;
import com.saho.gmm.vn.sc.repository.sc2.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Supplier> findAll() {
        return supplierRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Supplier> findById(String id) {
        return supplierRepository.findById(id);
    }

    @Override
    public Supplier create(Supplier entity) {
        return supplierRepository.save(entity);
    }

    @Override
    public Supplier update(String id, Supplier entity) {
        return supplierRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplierRepository.deleteById(id);
    }
}
