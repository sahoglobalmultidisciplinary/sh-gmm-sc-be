package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.SupplierContractService;
import com.saho.gmm.vn.sc.repository.entity.sc2.SupplierContract;
import com.saho.gmm.vn.sc.repository.sc2.SupplierContractRepository;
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
