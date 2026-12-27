package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.SupplierContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierContractRepository extends JpaRepository<SupplierContract, String> {
}
