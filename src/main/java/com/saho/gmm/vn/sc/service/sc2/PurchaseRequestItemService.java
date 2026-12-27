package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.PurchaseRequestItem;

import java.util.List;
import java.util.Optional;

public interface PurchaseRequestItemService {

    List<PurchaseRequestItem> findAll();

    Optional<PurchaseRequestItem> findById(String id);

    PurchaseRequestItem create(PurchaseRequestItem entity);

    PurchaseRequestItem update(String id, PurchaseRequestItem entity);

    void deleteById(String id);
}
