package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.PurchaseRequest;

import java.util.List;
import java.util.Optional;

public interface PurchaseRequestService {

    List<PurchaseRequest> findAll();

    Optional<PurchaseRequest> findById(String id);

    PurchaseRequest create(PurchaseRequest entity);

    PurchaseRequest update(String id, PurchaseRequest entity);

    void deleteById(String id);
}
