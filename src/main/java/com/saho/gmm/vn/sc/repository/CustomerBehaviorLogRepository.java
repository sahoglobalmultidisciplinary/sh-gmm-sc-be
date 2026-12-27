package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.CustomerBehaviorLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerBehaviorLogRepository extends JpaRepository<CustomerBehaviorLog, String> {
}
