package com.saho.gmm.vn.sc.repository.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.EmployeeShiftAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeShiftAssignmentRepository extends JpaRepository<EmployeeShiftAssignment, String> {
}
