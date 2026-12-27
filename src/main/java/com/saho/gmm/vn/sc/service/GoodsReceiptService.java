package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.GoodsReceipt;

import java.util.List;
import java.util.Optional;

public interface GoodsReceiptService {

    List<GoodsReceipt> findAll();

    Optional<GoodsReceipt> findById(String id);

    GoodsReceipt create(GoodsReceipt entity);

    GoodsReceipt update(String id, GoodsReceipt entity);

    void deleteById(String id);
}
