package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.StockAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockAlertRepository extends JpaRepository<StockAlert, String> {
}
