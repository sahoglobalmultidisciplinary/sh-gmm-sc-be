package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.MachinePerformanceLog;

import java.util.List;
import java.util.Optional;

public interface MachinePerformanceLogService {

    List<MachinePerformanceLog> findAll();

    Optional<MachinePerformanceLog> findById(String id);

    MachinePerformanceLog create(MachinePerformanceLog entity);

    MachinePerformanceLog update(String id, MachinePerformanceLog entity);

    void deleteById(String id);
}
