package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "production_stages")
@Getter
@Setter
public class ProductionStage extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "sequence")
    private Short sequence;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
}
