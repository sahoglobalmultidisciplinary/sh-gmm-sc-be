package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.CostAnalysis;

import java.util.List;
import java.util.Optional;

public interface CostAnalysisService {

    List<CostAnalysis> findAll();

    Optional<CostAnalysis> findById(String id);

    CostAnalysis create(CostAnalysis entity);

    CostAnalysis update(String id, CostAnalysis entity);

    void deleteById(String id);
}
