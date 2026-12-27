package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "contingency_scenarios")
@Getter
@Setter
public class ContingencyScenario extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "scenario_code", length = 100)
    private String scenarioCode;

    @Column(name = "scenario_name", length = 255)
    private String scenarioName;

    @Column(name = "risk_type", length = 100)
    private String riskType;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "trigger_conditions", columnDefinition = "TEXT")
    private String triggerConditions;

    @Column(name = "severity_level", length = 50)
    private String severityLevel;

    @Column(name = "required_resources", columnDefinition = "jsonb")
    private String requiredResources;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "last_tested_at")
    private OffsetDateTime lastTestedAt;

    @Column(name = "next_test_at")
    private OffsetDateTime nextTestAt;

    @Column(name = "created_by", length = 255)
    private String createdBy;
}
