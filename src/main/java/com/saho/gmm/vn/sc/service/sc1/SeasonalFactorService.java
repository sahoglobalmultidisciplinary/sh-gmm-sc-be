package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.SeasonalFactor;

import java.util.List;
import java.util.Optional;

public interface SeasonalFactorService {

    List<SeasonalFactor> findAll();

    Optional<SeasonalFactor> findById(String id);

    SeasonalFactor create(SeasonalFactor entity);

    SeasonalFactor update(String id, SeasonalFactor entity);

    void deleteById(String id);
}
