package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.EmployeeShiftAssignmentService;
import com.saho.gmm.vn.sc.repository.entity.EmployeeShiftAssignment;
import com.saho.gmm.vn.sc.repository.EmployeeShiftAssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeShiftAssignmentServiceImpl implements EmployeeShiftAssignmentService {

    private final EmployeeShiftAssignmentRepository employeeShiftAssignmentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeShiftAssignment> findAll() {
        return employeeShiftAssignmentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EmployeeShiftAssignment> findById(String id) {
        return employeeShiftAssignmentRepository.findById(id);
    }

    @Override
    public EmployeeShiftAssignment create(EmployeeShiftAssignment entity) {
        return employeeShiftAssignmentRepository.save(entity);
    }

    @Override
    public EmployeeShiftAssignment update(String id, EmployeeShiftAssignment entity) {
        return employeeShiftAssignmentRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        employeeShiftAssignmentRepository.deleteById(id);
    }
}
