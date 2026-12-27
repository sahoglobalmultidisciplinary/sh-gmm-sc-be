package com.saho.gmm.vn.sc.repository.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.CustomerBehaviorLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerBehaviorLogRepository extends JpaRepository<CustomerBehaviorLog, String> {
}
