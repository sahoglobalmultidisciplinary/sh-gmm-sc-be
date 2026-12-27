package com.saho.gmm.vn.sc.repository.entity.sc10;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "risk_alert_rules")
@Getter
@Setter
public class RiskAlertRule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "rule_code", length = 100)
    private String ruleCode;

    @Column(name = "rule_name", length = 255)
    private String ruleName;

    @Column(name = "event_type", length = 100)
    private String eventType;

    @Column(name = "severity_min", length = 50)
    private String severityMin;

    @Column(name = "condition_expr", columnDefinition = "TEXT")
    private String conditionExpr;

    @Column(name = "notify_teams", columnDefinition = "TEXT")
    private String notifyTeams;

    @Column(name = "notify_channels", columnDefinition = "TEXT")
    private String notifyChannels;

    @Column(name = "is_active")
    private Boolean isActive;
}
