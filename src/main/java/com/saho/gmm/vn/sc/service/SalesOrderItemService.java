package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SalesOrderItem;

import java.util.List;
import java.util.Optional;

public interface SalesOrderItemService {

    List<SalesOrderItem> findAll();

    Optional<SalesOrderItem> findById(String id);

    SalesOrderItem create(SalesOrderItem entity);

    SalesOrderItem update(String id, SalesOrderItem entity);

    void deleteById(String id);
}
