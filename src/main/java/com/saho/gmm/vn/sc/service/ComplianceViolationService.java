package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ComplianceViolation;

import java.util.List;
import java.util.Optional;

public interface ComplianceViolationService {

    List<ComplianceViolation> findAll();

    Optional<ComplianceViolation> findById(String id);

    ComplianceViolation create(ComplianceViolation entity);

    ComplianceViolation update(String id, ComplianceViolation entity);

    void deleteById(String id);
}
