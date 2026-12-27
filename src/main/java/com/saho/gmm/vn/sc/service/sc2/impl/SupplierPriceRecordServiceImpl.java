package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.SupplierPriceRecordService;
import com.saho.gmm.vn.sc.repository.entity.sc2.SupplierPriceRecord;
import com.saho.gmm.vn.sc.repository.sc2.SupplierPriceRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierPriceRecordServiceImpl implements SupplierPriceRecordService {

    private final SupplierPriceRecordRepository supplierPriceRecordRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplierPriceRecord> findAll() {
        return supplierPriceRecordRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplierPriceRecord> findById(String id) {
        return supplierPriceRecordRepository.findById(id);
    }

    @Override
    public SupplierPriceRecord create(SupplierPriceRecord entity) {
        return supplierPriceRecordRepository.save(entity);
    }

    @Override
    public SupplierPriceRecord update(String id, SupplierPriceRecord entity) {
        return supplierPriceRecordRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplierPriceRecordRepository.deleteById(id);
    }
}
