package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.TrendAnalysis;

import java.util.List;
import java.util.Optional;

public interface TrendAnalysisService {

    List<TrendAnalysis> findAll();

    Optional<TrendAnalysis> findById(String id);

    TrendAnalysis create(TrendAnalysis entity);

    TrendAnalysis update(String id, TrendAnalysis entity);

    void deleteById(String id);
}
