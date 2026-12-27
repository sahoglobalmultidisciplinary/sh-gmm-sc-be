package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.CustomerDeliveryFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerDeliveryFeedbackRepository extends JpaRepository<CustomerDeliveryFeedback, String> {
}
