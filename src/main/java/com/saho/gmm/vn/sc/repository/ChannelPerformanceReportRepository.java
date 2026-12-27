package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ChannelPerformanceReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChannelPerformanceReportRepository extends JpaRepository<ChannelPerformanceReport, String> {
}
