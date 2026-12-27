package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.PurchaseOrderItemService;
import com.saho.gmm.vn.sc.repository.entity.PurchaseOrderItem;
import com.saho.gmm.vn.sc.repository.PurchaseOrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

    private final PurchaseOrderItemRepository purchaseOrderItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PurchaseOrderItem> findAll() {
        return purchaseOrderItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PurchaseOrderItem> findById(String id) {
        return purchaseOrderItemRepository.findById(id);
    }

    @Override
    public PurchaseOrderItem create(PurchaseOrderItem entity) {
        return purchaseOrderItemRepository.save(entity);
    }

    @Override
    public PurchaseOrderItem update(String id, PurchaseOrderItem entity) {
        return purchaseOrderItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        purchaseOrderItemRepository.deleteById(id);
    }
}
