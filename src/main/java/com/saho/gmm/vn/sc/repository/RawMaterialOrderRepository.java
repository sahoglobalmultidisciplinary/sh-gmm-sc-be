package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.RawMaterialOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RawMaterialOrderRepository extends JpaRepository<RawMaterialOrder, String> {
}
