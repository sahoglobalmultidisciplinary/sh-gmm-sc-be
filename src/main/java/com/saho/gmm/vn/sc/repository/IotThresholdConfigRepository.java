package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.IotThresholdConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IotThresholdConfigRepository extends JpaRepository<IotThresholdConfig, String> {
}
