package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ChannelPerformanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChannelPerformanceRecordRepository extends JpaRepository<ChannelPerformanceRecord, String> {
}
