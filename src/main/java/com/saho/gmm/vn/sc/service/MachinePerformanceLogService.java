package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.MachinePerformanceLog;

import java.util.List;
import java.util.Optional;

public interface MachinePerformanceLogService {

    List<MachinePerformanceLog> findAll();

    Optional<MachinePerformanceLog> findById(String id);

    MachinePerformanceLog create(MachinePerformanceLog entity);

    MachinePerformanceLog update(String id, MachinePerformanceLog entity);

    void deleteById(String id);
}
