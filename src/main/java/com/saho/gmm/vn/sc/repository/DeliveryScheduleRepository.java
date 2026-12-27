package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DeliverySchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryScheduleRepository extends JpaRepository<DeliverySchedule, String> {
}
