package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.EmployeePerformanceLogService;
import com.saho.gmm.vn.sc.repository.entity.sc3.EmployeePerformanceLog;
import com.saho.gmm.vn.sc.repository.sc3.EmployeePerformanceLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeePerformanceLogServiceImpl implements EmployeePerformanceLogService {

    private final EmployeePerformanceLogRepository employeePerformanceLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<EmployeePerformanceLog> findAll() {
        return employeePerformanceLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EmployeePerformanceLog> findById(String id) {
        return employeePerformanceLogRepository.findById(id);
    }

    @Override
    public EmployeePerformanceLog create(EmployeePerformanceLog entity) {
        return employeePerformanceLogRepository.save(entity);
    }

    @Override
    public EmployeePerformanceLog update(String id, EmployeePerformanceLog entity) {
        return employeePerformanceLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        employeePerformanceLogRepository.deleteById(id);
    }
}
