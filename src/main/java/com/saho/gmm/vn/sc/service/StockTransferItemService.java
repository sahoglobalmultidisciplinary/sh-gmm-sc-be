package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.StockTransferItem;

import java.util.List;
import java.util.Optional;

public interface StockTransferItemService {

    List<StockTransferItem> findAll();

    Optional<StockTransferItem> findById(String id);

    StockTransferItem create(StockTransferItem entity);

    StockTransferItem update(String id, StockTransferItem entity);

    void deleteById(String id);
}
