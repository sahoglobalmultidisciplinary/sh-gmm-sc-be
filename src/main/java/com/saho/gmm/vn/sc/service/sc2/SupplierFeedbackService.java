package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.SupplierFeedback;

import java.util.List;
import java.util.Optional;

public interface SupplierFeedbackService {

    List<SupplierFeedback> findAll();

    Optional<SupplierFeedback> findById(String id);

    SupplierFeedback create(SupplierFeedback entity);

    SupplierFeedback update(String id, SupplierFeedback entity);

    void deleteById(String id);
}
