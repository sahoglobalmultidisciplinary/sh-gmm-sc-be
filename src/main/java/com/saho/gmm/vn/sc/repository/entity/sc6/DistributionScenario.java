package com.saho.gmm.vn.sc.repository.entity.sc6;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "distribution_scenarios")
@Getter
@Setter
public class DistributionScenario extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "scenario_name", length = 255)
    private String scenarioName;

    @Column(name = "channel_id", length = 36)
    private String channelId;

    @Column(name = "scenario_type", length = 100)
    private String scenarioType;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "parameters", columnDefinition = "jsonb")
    private String parameters;

    @Column(name = "expected_impact", columnDefinition = "TEXT")
    private String expectedImpact;

    @Column(name = "status", length = 50)
    private String status;
}
