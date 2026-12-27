package com.saho.gmm.vn.sc.service.sc7;

import com.saho.gmm.vn.sc.repository.entity.sc7.SalesOrderItem;

import java.util.List;
import java.util.Optional;

public interface SalesOrderItemService {

    List<SalesOrderItem> findAll();

    Optional<SalesOrderItem> findById(String id);

    SalesOrderItem create(SalesOrderItem entity);

    SalesOrderItem update(String id, SalesOrderItem entity);

    void deleteById(String id);
}
