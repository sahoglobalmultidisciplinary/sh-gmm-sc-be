package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.OrderReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderReportRepository extends JpaRepository<OrderReport, String> {
}
