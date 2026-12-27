package com.saho.gmm.vn.sc.service.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.CostAnalysis;

import java.util.List;
import java.util.Optional;

public interface CostAnalysisService {

    List<CostAnalysis> findAll();

    Optional<CostAnalysis> findById(String id);

    CostAnalysis create(CostAnalysis entity);

    CostAnalysis update(String id, CostAnalysis entity);

    void deleteById(String id);
}
