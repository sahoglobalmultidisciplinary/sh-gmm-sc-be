package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.MarketDataRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarketDataRecordRepository extends JpaRepository<MarketDataRecord, String> {
}
