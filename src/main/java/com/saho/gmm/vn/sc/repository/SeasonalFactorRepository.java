package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.SeasonalFactor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeasonalFactorRepository extends JpaRepository<SeasonalFactor, String> {
}
