package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.IncidentActionsTaken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentActionsTakenRepository extends JpaRepository<IncidentActionsTaken, String> {
}
