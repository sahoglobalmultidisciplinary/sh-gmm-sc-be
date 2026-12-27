package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.KpiDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KpiDefinitionRepository extends JpaRepository<KpiDefinition, String> {
}
