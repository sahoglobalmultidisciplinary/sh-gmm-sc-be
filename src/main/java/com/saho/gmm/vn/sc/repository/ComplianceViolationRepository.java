package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ComplianceViolation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplianceViolationRepository extends JpaRepository<ComplianceViolation, String> {
}
