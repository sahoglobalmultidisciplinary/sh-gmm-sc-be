package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.CustomerDeliveryFeedbackService;
import com.saho.gmm.vn.sc.repository.entity.CustomerDeliveryFeedback;
import com.saho.gmm.vn.sc.repository.CustomerDeliveryFeedbackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerDeliveryFeedbackServiceImpl implements CustomerDeliveryFeedbackService {

    private final CustomerDeliveryFeedbackRepository customerDeliveryFeedbackRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CustomerDeliveryFeedback> findAll() {
        return customerDeliveryFeedbackRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CustomerDeliveryFeedback> findById(String id) {
        return customerDeliveryFeedbackRepository.findById(id);
    }

    @Override
    public CustomerDeliveryFeedback create(CustomerDeliveryFeedback entity) {
        return customerDeliveryFeedbackRepository.save(entity);
    }

    @Override
    public CustomerDeliveryFeedback update(String id, CustomerDeliveryFeedback entity) {
        return customerDeliveryFeedbackRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        customerDeliveryFeedbackRepository.deleteById(id);
    }
}
