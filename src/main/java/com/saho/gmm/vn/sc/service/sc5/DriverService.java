package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.Driver;

import java.util.List;
import java.util.Optional;

public interface DriverService {

    List<Driver> findAll();

    Optional<Driver> findById(String id);

    Driver create(Driver entity);

    Driver update(String id, Driver entity);

    void deleteById(String id);
}
