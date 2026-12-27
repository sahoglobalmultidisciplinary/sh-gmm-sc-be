package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ScenarioSimulation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScenarioSimulationRepository extends JpaRepository<ScenarioSimulation, String> {
}
