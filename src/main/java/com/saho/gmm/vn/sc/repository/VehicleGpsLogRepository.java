package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.VehicleGpsLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleGpsLogRepository extends JpaRepository<VehicleGpsLog, String> {
}
