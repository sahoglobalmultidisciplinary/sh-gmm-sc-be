package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SalesOrder;

import java.util.List;
import java.util.Optional;

public interface SalesOrderService {

    List<SalesOrder> findAll();

    Optional<SalesOrder> findById(String id);

    SalesOrder create(SalesOrder entity);

    SalesOrder update(String id, SalesOrder entity);

    void deleteById(String id);
}
