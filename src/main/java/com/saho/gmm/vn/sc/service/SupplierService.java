package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Supplier;

import java.util.List;
import java.util.Optional;

public interface SupplierService {

    List<Supplier> findAll();

    Optional<Supplier> findById(String id);

    Supplier create(Supplier entity);

    Supplier update(String id, Supplier entity);

    void deleteById(String id);
}
