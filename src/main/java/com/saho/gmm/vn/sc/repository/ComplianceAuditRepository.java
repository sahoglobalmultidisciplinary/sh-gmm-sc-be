package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ComplianceAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplianceAuditRepository extends JpaRepository<ComplianceAudit, String> {
}
