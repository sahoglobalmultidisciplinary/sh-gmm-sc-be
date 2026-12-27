package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.IncidentAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentAssignmentRepository extends JpaRepository<IncidentAssignment, String> {
}
