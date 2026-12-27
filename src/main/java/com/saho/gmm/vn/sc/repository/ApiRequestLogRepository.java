package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ApiRequestLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApiRequestLogRepository extends JpaRepository<ApiRequestLog, String> {
}
