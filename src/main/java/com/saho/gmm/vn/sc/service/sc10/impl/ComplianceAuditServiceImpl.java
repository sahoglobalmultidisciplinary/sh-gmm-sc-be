package com.saho.gmm.vn.sc.service.sc10.impl;

import com.saho.gmm.vn.sc.service.sc10.ComplianceAuditService;
import com.saho.gmm.vn.sc.repository.entity.sc10.ComplianceAudit;
import com.saho.gmm.vn.sc.repository.sc10.ComplianceAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ComplianceAuditServiceImpl implements ComplianceAuditService {

    private final ComplianceAuditRepository complianceAuditRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceAudit> findAll() {
        return complianceAuditRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ComplianceAudit> findById(String id) {
        return complianceAuditRepository.findById(id);
    }

    @Override
    public ComplianceAudit create(ComplianceAudit entity) {
        return complianceAuditRepository.save(entity);
    }

    @Override
    public ComplianceAudit update(String id, ComplianceAudit entity) {
        return complianceAuditRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        complianceAuditRepository.deleteById(id);
    }
}
