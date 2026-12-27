package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.CarrierApiConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarrierApiConfigRepository extends JpaRepository<CarrierApiConfig, String> {
}
