package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.ProductionKpiReport;

import java.util.List;
import java.util.Optional;

public interface ProductionKpiReportService {

    List<ProductionKpiReport> findAll();

    Optional<ProductionKpiReport> findById(String id);

    ProductionKpiReport create(ProductionKpiReport entity);

    ProductionKpiReport update(String id, ProductionKpiReport entity);

    void deleteById(String id);
}
