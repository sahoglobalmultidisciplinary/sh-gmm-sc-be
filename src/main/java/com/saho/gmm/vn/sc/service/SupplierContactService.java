package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SupplierContact;

import java.util.List;
import java.util.Optional;

public interface SupplierContactService {

    List<SupplierContact> findAll();

    Optional<SupplierContact> findById(String id);

    SupplierContact create(SupplierContact entity);

    SupplierContact update(String id, SupplierContact entity);

    void deleteById(String id);
}
