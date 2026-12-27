package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ReturnStatusLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReturnStatusLogRepository extends JpaRepository<ReturnStatusLog, String> {
}
