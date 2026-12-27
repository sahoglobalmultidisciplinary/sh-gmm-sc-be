package com.saho.gmm.vn.sc.repository.entity.sc7;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "sales_channels")
@Getter
@Setter
public class SalesChannel extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "channel_type", length = 100)
    private String channelType;

    @Column(name = "platform_name", length = 255)
    private String platformName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "region", length = 255)
    private String region;

    @Column(name = "is_active")
    private Boolean isActive;
}
