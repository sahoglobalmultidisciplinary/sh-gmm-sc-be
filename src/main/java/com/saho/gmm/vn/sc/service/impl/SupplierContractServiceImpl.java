package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.SupplierContractService;
import com.saho.gmm.vn.sc.repository.entity.SupplierContract;
import com.saho.gmm.vn.sc.repository.SupplierContractRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierContractServiceImpl implements SupplierContractService {

    private final SupplierContractRepository supplierContractRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplierContract> findAll() {
        return supplierContractRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplierContract> findById(String id) {
        return supplierContractRepository.findById(id);
    }

    @Override
    public SupplierContract create(SupplierContract entity) {
        return supplierContractRepository.save(entity);
    }

    @Override
    public SupplierContract update(String id, SupplierContract entity) {
        return supplierContractRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplierContractRepository.deleteById(id);
    }
}
