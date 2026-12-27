package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.MarketDataSourceService;
import com.saho.gmm.vn.sc.repository.entity.sc1.MarketDataSource;
import com.saho.gmm.vn.sc.repository.sc1.MarketDataSourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MarketDataSourceServiceImpl implements MarketDataSourceService {

    private final MarketDataSourceRepository marketDataSourceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<MarketDataSource> findAll() {
        return marketDataSourceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MarketDataSource> findById(String id) {
        return marketDataSourceRepository.findById(id);
    }

    @Override
    public MarketDataSource create(MarketDataSource entity) {
        return marketDataSourceRepository.save(entity);
    }

    @Override
    public MarketDataSource update(String id, MarketDataSource entity) {
        return marketDataSourceRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        marketDataSourceRepository.deleteById(id);
    }
}
