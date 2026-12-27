package com.saho.gmm.vn.sc.repository.entity.sc1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "forecast_models")
@Getter
@Setter
public class ForecastModel extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "model_type", length = 100)
    private String modelType;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "parameters", columnDefinition = "jsonb")
    private String parameters;

    @Column(name = "is_active")
    private Boolean isActive;
}
