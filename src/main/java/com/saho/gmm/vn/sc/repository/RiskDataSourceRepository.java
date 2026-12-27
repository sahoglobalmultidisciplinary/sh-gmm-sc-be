package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.RiskDataSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiskDataSourceRepository extends JpaRepository<RiskDataSource, String> {
}
