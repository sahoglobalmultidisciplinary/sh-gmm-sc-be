package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Getter
@Setter
public class Employee extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "code", length = 100)
    private String code;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "department_id", length = 36)
    private String departmentId;

    @Column(name = "position", length = 255)
    private String position;

    @Column(name = "hire_date")
    private LocalDate hireDate;

    @Column(name = "skills", columnDefinition = "jsonb")
    private String skills;

    @Column(name = "is_active")
    private Boolean isActive;
}
