package com.saho.gmm.vn.sc.repository.entity.sc9;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "scenario_simulations")
@Getter
@Setter
public class ScenarioSimulation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "scenario_name", length = 255)
    private String scenarioName;

    @Column(name = "scenario_type", length = 100)
    private String scenarioType;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "input_parameters", columnDefinition = "jsonb")
    private String inputParameters;

    @Column(name = "simulation_result", columnDefinition = "jsonb")
    private String simulationResult;

    @Column(name = "outcome_summary", columnDefinition = "TEXT")
    private String outcomeSummary;

    @Column(name = "simulated_by", length = 255)
    private String simulatedBy;

    @Column(name = "status", length = 50)
    private String status;
}
