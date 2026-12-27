package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ComplianceRegulation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplianceRegulationRepository extends JpaRepository<ComplianceRegulation, String> {
}
