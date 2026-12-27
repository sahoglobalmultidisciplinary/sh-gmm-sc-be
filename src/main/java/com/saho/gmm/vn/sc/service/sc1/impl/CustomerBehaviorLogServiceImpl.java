package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.CustomerBehaviorLogService;
import com.saho.gmm.vn.sc.repository.entity.sc1.CustomerBehaviorLog;
import com.saho.gmm.vn.sc.repository.sc1.CustomerBehaviorLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerBehaviorLogServiceImpl implements CustomerBehaviorLogService {

    private final CustomerBehaviorLogRepository customerBehaviorLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CustomerBehaviorLog> findAll() {
        return customerBehaviorLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CustomerBehaviorLog> findById(String id) {
        return customerBehaviorLogRepository.findById(id);
    }

    @Override
    public CustomerBehaviorLog create(CustomerBehaviorLog entity) {
        return customerBehaviorLogRepository.save(entity);
    }

    @Override
    public CustomerBehaviorLog update(String id, CustomerBehaviorLog entity) {
        return customerBehaviorLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        customerBehaviorLogRepository.deleteById(id);
    }
}
