package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.ComplianceAudit;

import java.util.List;
import java.util.Optional;

public interface ComplianceAuditService {

    List<ComplianceAudit> findAll();

    Optional<ComplianceAudit> findById(String id);

    ComplianceAudit create(ComplianceAudit entity);

    ComplianceAudit update(String id, ComplianceAudit entity);

    void deleteById(String id);
}
