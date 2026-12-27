package com.saho.gmm.vn.sc.service.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.CostComparisonReport;

import java.util.List;
import java.util.Optional;

public interface CostComparisonReportService {

    List<CostComparisonReport> findAll();

    Optional<CostComparisonReport> findById(String id);

    CostComparisonReport create(CostComparisonReport entity);

    CostComparisonReport update(String id, CostComparisonReport entity);

    void deleteById(String id);
}
