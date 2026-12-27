package com.saho.gmm.vn.sc.service.sc4;

import com.saho.gmm.vn.sc.repository.entity.sc4.GoodsReceipt;

import java.util.List;
import java.util.Optional;

public interface GoodsReceiptService {

    List<GoodsReceipt> findAll();

    Optional<GoodsReceipt> findById(String id);

    GoodsReceipt create(GoodsReceipt entity);

    GoodsReceipt update(String id, GoodsReceipt entity);

    void deleteById(String id);
}
