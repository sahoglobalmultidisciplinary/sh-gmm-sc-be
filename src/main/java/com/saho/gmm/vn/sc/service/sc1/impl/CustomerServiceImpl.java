package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.CustomerService;
import com.saho.gmm.vn.sc.repository.entity.sc1.Customer;
import com.saho.gmm.vn.sc.repository.sc1.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Customer> findById(String id) {
        return customerRepository.findById(id);
    }

    @Override
    public Customer create(Customer entity) {
        return customerRepository.save(entity);
    }

    @Override
    public Customer update(String id, Customer entity) {
        return customerRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        customerRepository.deleteById(id);
    }
}
