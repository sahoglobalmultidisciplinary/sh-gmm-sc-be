package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ComplianceRegulation;

import java.util.List;
import java.util.Optional;

public interface ComplianceRegulationService {

    List<ComplianceRegulation> findAll();

    Optional<ComplianceRegulation> findById(String id);

    ComplianceRegulation create(ComplianceRegulation entity);

    ComplianceRegulation update(String id, ComplianceRegulation entity);

    void deleteById(String id);
}
