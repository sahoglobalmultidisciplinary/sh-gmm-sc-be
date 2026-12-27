package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.CustomerBehaviorLog;

import java.util.List;
import java.util.Optional;

public interface CustomerBehaviorLogService {

    List<CustomerBehaviorLog> findAll();

    Optional<CustomerBehaviorLog> findById(String id);

    CustomerBehaviorLog create(CustomerBehaviorLog entity);

    CustomerBehaviorLog update(String id, CustomerBehaviorLog entity);

    void deleteById(String id);
}
