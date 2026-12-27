package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.TrendAnalysisService;
import com.saho.gmm.vn.sc.repository.entity.TrendAnalysis;
import com.saho.gmm.vn.sc.repository.TrendAnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class TrendAnalysisServiceImpl implements TrendAnalysisService {

    private final TrendAnalysisRepository trendAnalysisRepository;

    @Override
    @Transactional(readOnly = true)
    public List<TrendAnalysis> findAll() {
        return trendAnalysisRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TrendAnalysis> findById(String id) {
        return trendAnalysisRepository.findById(id);
    }

    @Override
    public TrendAnalysis create(TrendAnalysis entity) {
        return trendAnalysisRepository.save(entity);
    }

    @Override
    public TrendAnalysis update(String id, TrendAnalysis entity) {
        return trendAnalysisRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        trendAnalysisRepository.deleteById(id);
    }
}
