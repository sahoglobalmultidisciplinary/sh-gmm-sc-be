package com.saho.gmm.vn.sc.repository.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.AiPredictionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AiPredictionModelRepository extends JpaRepository<AiPredictionModel, String> {
}
