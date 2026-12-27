package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.PurchaseOrderService;
import com.saho.gmm.vn.sc.repository.entity.PurchaseOrder;
import com.saho.gmm.vn.sc.repository.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PurchaseOrder> findAll() {
        return purchaseOrderRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PurchaseOrder> findById(String id) {
        return purchaseOrderRepository.findById(id);
    }

    @Override
    public PurchaseOrder create(PurchaseOrder entity) {
        return purchaseOrderRepository.save(entity);
    }

    @Override
    public PurchaseOrder update(String id, PurchaseOrder entity) {
        return purchaseOrderRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        purchaseOrderRepository.deleteById(id);
    }
}
