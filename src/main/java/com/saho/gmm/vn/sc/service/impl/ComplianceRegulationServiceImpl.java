package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ComplianceRegulationService;
import com.saho.gmm.vn.sc.repository.entity.ComplianceRegulation;
import com.saho.gmm.vn.sc.repository.ComplianceRegulationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ComplianceRegulationServiceImpl implements ComplianceRegulationService {

    private final ComplianceRegulationRepository complianceRegulationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceRegulation> findAll() {
        return complianceRegulationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ComplianceRegulation> findById(String id) {
        return complianceRegulationRepository.findById(id);
    }

    @Override
    public ComplianceRegulation create(ComplianceRegulation entity) {
        return complianceRegulationRepository.save(entity);
    }

    @Override
    public ComplianceRegulation update(String id, ComplianceRegulation entity) {
        return complianceRegulationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        complianceRegulationRepository.deleteById(id);
    }
}
