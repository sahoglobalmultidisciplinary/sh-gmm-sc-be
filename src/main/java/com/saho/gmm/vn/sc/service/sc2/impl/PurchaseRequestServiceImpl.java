package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.PurchaseRequestService;
import com.saho.gmm.vn.sc.repository.entity.sc2.PurchaseRequest;
import com.saho.gmm.vn.sc.repository.sc2.PurchaseRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PurchaseRequestServiceImpl implements PurchaseRequestService {

    private final PurchaseRequestRepository purchaseRequestRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PurchaseRequest> findAll() {
        return purchaseRequestRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PurchaseRequest> findById(String id) {
        return purchaseRequestRepository.findById(id);
    }

    @Override
    public PurchaseRequest create(PurchaseRequest entity) {
        return purchaseRequestRepository.save(entity);
    }

    @Override
    public PurchaseRequest update(String id, PurchaseRequest entity) {
        return purchaseRequestRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        purchaseRequestRepository.deleteById(id);
    }
}
