package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.EmployeeShiftAssignment;

import java.util.List;
import java.util.Optional;

public interface EmployeeShiftAssignmentService {

    List<EmployeeShiftAssignment> findAll();

    Optional<EmployeeShiftAssignment> findById(String id);

    EmployeeShiftAssignment create(EmployeeShiftAssignment entity);

    EmployeeShiftAssignment update(String id, EmployeeShiftAssignment entity);

    void deleteById(String id);
}
