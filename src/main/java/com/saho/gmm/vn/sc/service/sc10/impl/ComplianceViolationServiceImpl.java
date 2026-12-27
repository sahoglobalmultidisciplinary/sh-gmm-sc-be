package com.saho.gmm.vn.sc.service.sc10.impl;

import com.saho.gmm.vn.sc.service.sc10.ComplianceViolationService;
import com.saho.gmm.vn.sc.repository.entity.sc10.ComplianceViolation;
import com.saho.gmm.vn.sc.repository.sc10.ComplianceViolationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ComplianceViolationServiceImpl implements ComplianceViolationService {

    private final ComplianceViolationRepository complianceViolationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceViolation> findAll() {
        return complianceViolationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ComplianceViolation> findById(String id) {
        return complianceViolationRepository.findById(id);
    }

    @Override
    public ComplianceViolation create(ComplianceViolation entity) {
        return complianceViolationRepository.save(entity);
    }

    @Override
    public ComplianceViolation update(String id, ComplianceViolation entity) {
        return complianceViolationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        complianceViolationRepository.deleteById(id);
    }
}
