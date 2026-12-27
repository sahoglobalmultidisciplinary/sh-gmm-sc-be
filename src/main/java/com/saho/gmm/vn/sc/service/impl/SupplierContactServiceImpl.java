package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.SupplierContactService;
import com.saho.gmm.vn.sc.repository.entity.SupplierContact;
import com.saho.gmm.vn.sc.repository.SupplierContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierContactServiceImpl implements SupplierContactService {

    private final SupplierContactRepository supplierContactRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplierContact> findAll() {
        return supplierContactRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplierContact> findById(String id) {
        return supplierContactRepository.findById(id);
    }

    @Override
    public SupplierContact create(SupplierContact entity) {
        return supplierContactRepository.save(entity);
    }

    @Override
    public SupplierContact update(String id, SupplierContact entity) {
        return supplierContactRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplierContactRepository.deleteById(id);
    }
}
