package com.saho.gmm.vn.sc.repository.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.RiskAlertNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiskAlertNotificationRepository extends JpaRepository<RiskAlertNotification, String> {
}
