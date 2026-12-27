package com.saho.gmm.vn.sc.service.sc8;

import com.saho.gmm.vn.sc.repository.entity.sc8.PartnerPerformanceEvaluation;

import java.util.List;
import java.util.Optional;

public interface PartnerPerformanceEvaluationService {

    List<PartnerPerformanceEvaluation> findAll();

    Optional<PartnerPerformanceEvaluation> findById(String id);

    PartnerPerformanceEvaluation create(PartnerPerformanceEvaluation entity);

    PartnerPerformanceEvaluation update(String id, PartnerPerformanceEvaluation entity);

    void deleteById(String id);
}
