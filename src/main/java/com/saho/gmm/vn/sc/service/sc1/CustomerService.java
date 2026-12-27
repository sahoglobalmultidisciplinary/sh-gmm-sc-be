package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    List<Customer> findAll();

    Optional<Customer> findById(String id);

    Customer create(Customer entity);

    Customer update(String id, Customer entity);

    void deleteById(String id);
}
