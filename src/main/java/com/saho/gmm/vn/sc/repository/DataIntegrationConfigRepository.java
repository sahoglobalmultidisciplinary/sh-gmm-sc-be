package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DataIntegrationConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DataIntegrationConfigRepository extends JpaRepository<DataIntegrationConfig, String> {
}
