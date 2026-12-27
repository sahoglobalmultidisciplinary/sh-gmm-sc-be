package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.RiskAlertRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiskAlertRuleRepository extends JpaRepository<RiskAlertRule, String> {
}
