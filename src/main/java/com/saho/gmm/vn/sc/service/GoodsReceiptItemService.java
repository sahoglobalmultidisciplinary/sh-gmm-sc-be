package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.GoodsReceiptItem;

import java.util.List;
import java.util.Optional;

public interface GoodsReceiptItemService {

    List<GoodsReceiptItem> findAll();

    Optional<GoodsReceiptItem> findById(String id);

    GoodsReceiptItem create(GoodsReceiptItem entity);

    GoodsReceiptItem update(String id, GoodsReceiptItem entity);

    void deleteById(String id);
}
