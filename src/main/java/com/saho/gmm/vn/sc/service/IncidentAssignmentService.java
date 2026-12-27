package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.IncidentAssignment;

import java.util.List;
import java.util.Optional;

public interface IncidentAssignmentService {

    List<IncidentAssignment> findAll();

    Optional<IncidentAssignment> findById(String id);

    IncidentAssignment create(IncidentAssignment entity);

    IncidentAssignment update(String id, IncidentAssignment entity);

    void deleteById(String id);
}
