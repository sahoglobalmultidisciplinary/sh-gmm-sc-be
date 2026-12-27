package com.saho.gmm.vn.sc.repository.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "supplier_category_mappings")
@Getter
@Setter
public class SupplierCategoryMapping extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "supplier_id", length = 36)
    private String supplierId;

    @Column(name = "category_id", length = 36)
    private String categoryId;
}
