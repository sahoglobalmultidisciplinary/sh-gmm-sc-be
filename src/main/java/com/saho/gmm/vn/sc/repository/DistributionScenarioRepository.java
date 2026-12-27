package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DistributionScenario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistributionScenarioRepository extends JpaRepository<DistributionScenario, String> {
}
