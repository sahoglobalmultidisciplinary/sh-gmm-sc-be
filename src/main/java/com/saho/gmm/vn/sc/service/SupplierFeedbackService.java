package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SupplierFeedback;

import java.util.List;
import java.util.Optional;

public interface SupplierFeedbackService {

    List<SupplierFeedback> findAll();

    Optional<SupplierFeedback> findById(String id);

    SupplierFeedback create(SupplierFeedback entity);

    SupplierFeedback update(String id, SupplierFeedback entity);

    void deleteById(String id);
}
