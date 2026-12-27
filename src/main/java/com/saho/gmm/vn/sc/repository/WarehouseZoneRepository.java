package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.WarehouseZone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WarehouseZoneRepository extends JpaRepository<WarehouseZone, String> {
}
