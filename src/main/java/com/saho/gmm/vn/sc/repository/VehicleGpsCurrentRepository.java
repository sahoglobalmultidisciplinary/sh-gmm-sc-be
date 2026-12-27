package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.VehicleGpsCurrent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleGpsCurrentRepository extends JpaRepository<VehicleGpsCurrent, String> {
}
