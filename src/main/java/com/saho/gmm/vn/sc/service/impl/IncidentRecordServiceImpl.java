package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.IncidentRecordService;
import com.saho.gmm.vn.sc.repository.entity.IncidentRecord;
import com.saho.gmm.vn.sc.repository.IncidentRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class IncidentRecordServiceImpl implements IncidentRecordService {

    private final IncidentRecordRepository incidentRecordRepository;

    @Override
    @Transactional(readOnly = true)
    public List<IncidentRecord> findAll() {
        return incidentRecordRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IncidentRecord> findById(String id) {
        return incidentRecordRepository.findById(id);
    }

    @Override
    public IncidentRecord create(IncidentRecord entity) {
        return incidentRecordRepository.save(entity);
    }

    @Override
    public IncidentRecord update(String id, IncidentRecord entity) {
        return incidentRecordRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        incidentRecordRepository.deleteById(id);
    }
}
