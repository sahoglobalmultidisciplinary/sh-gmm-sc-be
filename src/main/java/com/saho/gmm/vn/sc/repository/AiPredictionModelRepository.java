package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.AiPredictionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AiPredictionModelRepository extends JpaRepository<AiPredictionModel, String> {
}
