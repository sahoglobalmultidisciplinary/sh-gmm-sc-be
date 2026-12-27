package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "contingency_plan_actions")
@Getter
@Setter
public class ContingencyPlanAction extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "scenario_id", length = 36)
    private String scenarioId;

    @Column(name = "action_order")
    private Integer actionOrder;

    @Column(name = "action_code", length = 100)
    private String actionCode;

    @Column(name = "action_name", length = 255)
    private String actionName;

    @Column(name = "action_type", length = 100)
    private String actionType;

    @Column(name = "responsible_team", length = 255)
    private String responsibleTeam;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "estimated_duration_hours")
    private Integer estimatedDurationHours;

    @Column(name = "auto_trigger")
    private Boolean autoTrigger;
}
