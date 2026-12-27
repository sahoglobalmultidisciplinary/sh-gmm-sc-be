package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.IntegrationSystem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IntegrationSystemRepository extends JpaRepository<IntegrationSystem, String> {
}
