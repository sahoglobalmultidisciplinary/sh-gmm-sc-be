package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.RawMaterialOrder;

import java.util.List;
import java.util.Optional;

public interface RawMaterialOrderService {

    List<RawMaterialOrder> findAll();

    Optional<RawMaterialOrder> findById(String id);

    RawMaterialOrder create(RawMaterialOrder entity);

    RawMaterialOrder update(String id, RawMaterialOrder entity);

    void deleteById(String id);
}
