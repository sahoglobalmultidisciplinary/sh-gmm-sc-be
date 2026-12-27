package com.saho.gmm.vn.sc.service.sc10.impl;

import com.saho.gmm.vn.sc.service.sc10.IncidentActionsTakenService;
import com.saho.gmm.vn.sc.repository.entity.sc10.IncidentActionsTaken;
import com.saho.gmm.vn.sc.repository.sc10.IncidentActionsTakenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class IncidentActionsTakenServiceImpl implements IncidentActionsTakenService {

    private final IncidentActionsTakenRepository incidentActionsTakenRepository;

    @Override
    @Transactional(readOnly = true)
    public List<IncidentActionsTaken> findAll() {
        return incidentActionsTakenRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IncidentActionsTaken> findById(String id) {
        return incidentActionsTakenRepository.findById(id);
    }

    @Override
    public IncidentActionsTaken create(IncidentActionsTaken entity) {
        return incidentActionsTakenRepository.save(entity);
    }

    @Override
    public IncidentActionsTaken update(String id, IncidentActionsTaken entity) {
        return incidentActionsTakenRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        incidentActionsTakenRepository.deleteById(id);
    }
}
