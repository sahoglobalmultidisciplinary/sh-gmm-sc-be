package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.DispatchOrder;

import java.util.List;
import java.util.Optional;

public interface DispatchOrderService {

    List<DispatchOrder> findAll();

    Optional<DispatchOrder> findById(String id);

    DispatchOrder create(DispatchOrder entity);

    DispatchOrder update(String id, DispatchOrder entity);

    void deleteById(String id);
}
