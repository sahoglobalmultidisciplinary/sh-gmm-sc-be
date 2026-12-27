package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.MarketTrendService;
import com.saho.gmm.vn.sc.repository.entity.MarketTrend;
import com.saho.gmm.vn.sc.repository.MarketTrendRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MarketTrendServiceImpl implements MarketTrendService {

    private final MarketTrendRepository marketTrendRepository;

    @Override
    @Transactional(readOnly = true)
    public List<MarketTrend> findAll() {
        return marketTrendRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MarketTrend> findById(String id) {
        return marketTrendRepository.findById(id);
    }

    @Override
    public MarketTrend create(MarketTrend entity) {
        return marketTrendRepository.save(entity);
    }

    @Override
    public MarketTrend update(String id, MarketTrend entity) {
        return marketTrendRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        marketTrendRepository.deleteById(id);
    }
}
