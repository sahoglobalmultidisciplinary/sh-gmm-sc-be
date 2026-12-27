package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.OrderReport;

import java.util.List;
import java.util.Optional;

public interface OrderReportService {

    List<OrderReport> findAll();

    Optional<OrderReport> findById(String id);

    OrderReport create(OrderReport entity);

    OrderReport update(String id, OrderReport entity);

    void deleteById(String id);
}
