package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PoPaymentSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PoPaymentScheduleRepository extends JpaRepository<PoPaymentSchedule, String> {
}
