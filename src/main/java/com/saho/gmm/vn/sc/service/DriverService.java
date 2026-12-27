package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Driver;

import java.util.List;
import java.util.Optional;

public interface DriverService {

    List<Driver> findAll();

    Optional<Driver> findById(String id);

    Driver create(Driver entity);

    Driver update(String id, Driver entity);

    void deleteById(String id);
}
