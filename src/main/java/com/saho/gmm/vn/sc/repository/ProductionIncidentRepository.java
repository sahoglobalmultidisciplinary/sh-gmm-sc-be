package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ProductionIncident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductionIncidentRepository extends JpaRepository<ProductionIncident, String> {
}
