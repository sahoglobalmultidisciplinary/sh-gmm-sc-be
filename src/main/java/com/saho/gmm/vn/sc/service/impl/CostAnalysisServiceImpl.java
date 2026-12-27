package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.CostAnalysisService;
import com.saho.gmm.vn.sc.repository.entity.CostAnalysis;
import com.saho.gmm.vn.sc.repository.CostAnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CostAnalysisServiceImpl implements CostAnalysisService {

    private final CostAnalysisRepository costAnalysisRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CostAnalysis> findAll() {
        return costAnalysisRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CostAnalysis> findById(String id) {
        return costAnalysisRepository.findById(id);
    }

    @Override
    public CostAnalysis create(CostAnalysis entity) {
        return costAnalysisRepository.save(entity);
    }

    @Override
    public CostAnalysis update(String id, CostAnalysis entity) {
        return costAnalysisRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        costAnalysisRepository.deleteById(id);
    }
}
