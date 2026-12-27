package com.saho.gmm.vn.sc.repository.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.KpiDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KpiDefinitionRepository extends JpaRepository<KpiDefinition, String> {
}
