package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.SupplierContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierContactRepository extends JpaRepository<SupplierContact, String> {
}
