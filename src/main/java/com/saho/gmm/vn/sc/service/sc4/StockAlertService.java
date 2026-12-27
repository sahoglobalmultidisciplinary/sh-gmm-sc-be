package com.saho.gmm.vn.sc.service.sc4;

import com.saho.gmm.vn.sc.repository.entity.sc4.StockAlert;

import java.util.List;
import java.util.Optional;

public interface StockAlertService {

    List<StockAlert> findAll();

    Optional<StockAlert> findById(String id);

    StockAlert create(StockAlert entity);

    StockAlert update(String id, StockAlert entity);

    void deleteById(String id);
}
