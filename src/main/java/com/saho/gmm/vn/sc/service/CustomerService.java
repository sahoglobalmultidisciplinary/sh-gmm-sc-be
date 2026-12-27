package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    List<Customer> findAll();

    Optional<Customer> findById(String id);

    Customer create(Customer entity);

    Customer update(String id, Customer entity);

    void deleteById(String id);
}
