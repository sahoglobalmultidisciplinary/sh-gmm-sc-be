package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.IncidentAssignment;

import java.util.List;
import java.util.Optional;

public interface IncidentAssignmentService {

    List<IncidentAssignment> findAll();

    Optional<IncidentAssignment> findById(String id);

    IncidentAssignment create(IncidentAssignment entity);

    IncidentAssignment update(String id, IncidentAssignment entity);

    void deleteById(String id);
}
