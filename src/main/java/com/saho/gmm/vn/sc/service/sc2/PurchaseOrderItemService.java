package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.PurchaseOrderItem;

import java.util.List;
import java.util.Optional;

public interface PurchaseOrderItemService {

    List<PurchaseOrderItem> findAll();

    Optional<PurchaseOrderItem> findById(String id);

    PurchaseOrderItem create(PurchaseOrderItem entity);

    PurchaseOrderItem update(String id, PurchaseOrderItem entity);

    void deleteById(String id);
}
