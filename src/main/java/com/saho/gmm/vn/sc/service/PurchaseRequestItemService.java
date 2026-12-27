package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.PurchaseRequestItem;

import java.util.List;
import java.util.Optional;

public interface PurchaseRequestItemService {

    List<PurchaseRequestItem> findAll();

    Optional<PurchaseRequestItem> findById(String id);

    PurchaseRequestItem create(PurchaseRequestItem entity);

    PurchaseRequestItem update(String id, PurchaseRequestItem entity);

    void deleteById(String id);
}
