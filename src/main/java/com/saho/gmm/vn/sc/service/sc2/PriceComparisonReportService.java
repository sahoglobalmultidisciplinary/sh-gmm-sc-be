package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.PriceComparisonReport;

import java.util.List;
import java.util.Optional;

public interface PriceComparisonReportService {

    List<PriceComparisonReport> findAll();

    Optional<PriceComparisonReport> findById(String id);

    PriceComparisonReport create(PriceComparisonReport entity);

    PriceComparisonReport update(String id, PriceComparisonReport entity);

    void deleteById(String id);
}
