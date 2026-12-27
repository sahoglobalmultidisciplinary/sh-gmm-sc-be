package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.PurchaseOrderService;
import com.saho.gmm.vn.sc.repository.entity.sc2.PurchaseOrder;
import com.saho.gmm.vn.sc.repository.sc2.PurchaseOrderRepository;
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
