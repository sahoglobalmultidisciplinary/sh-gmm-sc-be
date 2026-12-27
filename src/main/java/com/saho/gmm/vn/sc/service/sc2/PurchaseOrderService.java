package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.PurchaseOrder;

import java.util.List;
import java.util.Optional;

public interface PurchaseOrderService {

    List<PurchaseOrder> findAll();

    Optional<PurchaseOrder> findById(String id);

    PurchaseOrder create(PurchaseOrder entity);

    PurchaseOrder update(String id, PurchaseOrder entity);

    void deleteById(String id);
}
