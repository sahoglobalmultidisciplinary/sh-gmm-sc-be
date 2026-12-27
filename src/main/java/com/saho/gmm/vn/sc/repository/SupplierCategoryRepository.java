package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.SupplierCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierCategoryRepository extends JpaRepository<SupplierCategory, String> {
}
