package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SeasonalFactor;

import java.util.List;
import java.util.Optional;

public interface SeasonalFactorService {

    List<SeasonalFactor> findAll();

    Optional<SeasonalFactor> findById(String id);

    SeasonalFactor create(SeasonalFactor entity);

    SeasonalFactor update(String id, SeasonalFactor entity);

    void deleteById(String id);
}
