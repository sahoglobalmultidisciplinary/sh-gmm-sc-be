package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.IncidentAssignmentService;
import com.saho.gmm.vn.sc.repository.entity.IncidentAssignment;
import com.saho.gmm.vn.sc.repository.IncidentAssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class IncidentAssignmentServiceImpl implements IncidentAssignmentService {

    private final IncidentAssignmentRepository incidentAssignmentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<IncidentAssignment> findAll() {
        return incidentAssignmentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IncidentAssignment> findById(String id) {
        return incidentAssignmentRepository.findById(id);
    }

    @Override
    public IncidentAssignment create(IncidentAssignment entity) {
        return incidentAssignmentRepository.save(entity);
    }

    @Override
    public IncidentAssignment update(String id, IncidentAssignment entity) {
        return incidentAssignmentRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        incidentAssignmentRepository.deleteById(id);
    }
}
