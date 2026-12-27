package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SupplierContract;

import java.util.List;
import java.util.Optional;

public interface SupplierContractService {

    List<SupplierContract> findAll();

    Optional<SupplierContract> findById(String id);

    SupplierContract create(SupplierContract entity);

    SupplierContract update(String id, SupplierContract entity);

    void deleteById(String id);
}
