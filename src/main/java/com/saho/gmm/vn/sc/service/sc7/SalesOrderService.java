package com.saho.gmm.vn.sc.service.sc7;

import com.saho.gmm.vn.sc.repository.entity.sc7.SalesOrder;

import java.util.List;
import java.util.Optional;

public interface SalesOrderService {

    List<SalesOrder> findAll();

    Optional<SalesOrder> findById(String id);

    SalesOrder create(SalesOrder entity);

    SalesOrder update(String id, SalesOrder entity);

    void deleteById(String id);
}
