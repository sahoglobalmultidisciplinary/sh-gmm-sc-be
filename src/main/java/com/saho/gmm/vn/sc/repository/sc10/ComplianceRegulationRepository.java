package com.saho.gmm.vn.sc.repository.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.ComplianceRegulation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplianceRegulationRepository extends JpaRepository<ComplianceRegulation, String> {
}
