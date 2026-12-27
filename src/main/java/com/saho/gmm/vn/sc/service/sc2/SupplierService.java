package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.Supplier;

import java.util.List;
import java.util.Optional;

public interface SupplierService {

    List<Supplier> findAll();

    Optional<Supplier> findById(String id);

    Supplier create(Supplier entity);

    Supplier update(String id, Supplier entity);

    void deleteById(String id);
}
