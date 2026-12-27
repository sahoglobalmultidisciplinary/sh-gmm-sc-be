package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.EmployeeShiftAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeShiftAssignmentRepository extends JpaRepository<EmployeeShiftAssignment, String> {
}
