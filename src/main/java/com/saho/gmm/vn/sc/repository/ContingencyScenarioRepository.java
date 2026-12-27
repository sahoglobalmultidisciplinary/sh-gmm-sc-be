package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ContingencyScenario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContingencyScenarioRepository extends JpaRepository<ContingencyScenario, String> {
}
