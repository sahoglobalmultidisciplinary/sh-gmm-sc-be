package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.PurchaseRequestItemService;
import com.saho.gmm.vn.sc.repository.entity.sc2.PurchaseRequestItem;
import com.saho.gmm.vn.sc.repository.sc2.PurchaseRequestItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PurchaseRequestItemServiceImpl implements PurchaseRequestItemService {

    private final PurchaseRequestItemRepository purchaseRequestItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PurchaseRequestItem> findAll() {
        return purchaseRequestItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PurchaseRequestItem> findById(String id) {
        return purchaseRequestItemRepository.findById(id);
    }

    @Override
    public PurchaseRequestItem create(PurchaseRequestItem entity) {
        return purchaseRequestItemRepository.save(entity);
    }

    @Override
    public PurchaseRequestItem update(String id, PurchaseRequestItem entity) {
        return purchaseRequestItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        purchaseRequestItemRepository.deleteById(id);
    }
}
