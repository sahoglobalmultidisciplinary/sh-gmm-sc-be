package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.CustomerDeliveryFeedback;

import java.util.List;
import java.util.Optional;

public interface CustomerDeliveryFeedbackService {

    List<CustomerDeliveryFeedback> findAll();

    Optional<CustomerDeliveryFeedback> findById(String id);

    CustomerDeliveryFeedback create(CustomerDeliveryFeedback entity);

    CustomerDeliveryFeedback update(String id, CustomerDeliveryFeedback entity);

    void deleteById(String id);
}
