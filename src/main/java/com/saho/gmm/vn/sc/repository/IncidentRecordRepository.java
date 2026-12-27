package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.IncidentRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentRecordRepository extends JpaRepository<IncidentRecord, String> {
}
