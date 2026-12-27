package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.MachinePerformanceLogService;
import com.saho.gmm.vn.sc.repository.entity.MachinePerformanceLog;
import com.saho.gmm.vn.sc.repository.MachinePerformanceLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MachinePerformanceLogServiceImpl implements MachinePerformanceLogService {

    private final MachinePerformanceLogRepository machinePerformanceLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<MachinePerformanceLog> findAll() {
        return machinePerformanceLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MachinePerformanceLog> findById(String id) {
        return machinePerformanceLogRepository.findById(id);
    }

    @Override
    public MachinePerformanceLog create(MachinePerformanceLog entity) {
        return machinePerformanceLogRepository.save(entity);
    }

    @Override
    public MachinePerformanceLog update(String id, MachinePerformanceLog entity) {
        return machinePerformanceLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        machinePerformanceLogRepository.deleteById(id);
    }
}
