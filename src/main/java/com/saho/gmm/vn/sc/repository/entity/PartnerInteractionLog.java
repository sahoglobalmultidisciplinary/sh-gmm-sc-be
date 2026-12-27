package com.saho.gmm.vn.sc.repository.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "partner_interaction_logs")
@Getter
@Setter
public class PartnerInteractionLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "partner_id", length = 36)
    private String partnerId;

    @Column(name = "interaction_type", length = 100)
    private String interactionType;

    @Column(name = "subject", length = 255)
    private String subject;

    @Column(name = "summary", columnDefinition = "TEXT")
    private String summary;

    @Column(name = "recorded_by", length = 255)
    private String recordedBy;
}
