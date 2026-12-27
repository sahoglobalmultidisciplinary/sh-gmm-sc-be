package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.EmployeePerformanceLog;

import java.util.List;
import java.util.Optional;

public interface EmployeePerformanceLogService {

    List<EmployeePerformanceLog> findAll();

    Optional<EmployeePerformanceLog> findById(String id);

    EmployeePerformanceLog create(EmployeePerformanceLog entity);

    EmployeePerformanceLog update(String id, EmployeePerformanceLog entity);

    void deleteById(String id);
}
