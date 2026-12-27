package com.saho.gmm.vn.sc.service.sc4;

import com.saho.gmm.vn.sc.repository.entity.sc4.StockTransfer;

import java.util.List;
import java.util.Optional;

public interface StockTransferService {

    List<StockTransfer> findAll();

    Optional<StockTransfer> findById(String id);

    StockTransfer create(StockTransfer entity);

    StockTransfer update(String id, StockTransfer entity);

    void deleteById(String id);
}
