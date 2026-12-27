package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.MarketDataRecordService;
import com.saho.gmm.vn.sc.repository.entity.sc1.MarketDataRecord;
import com.saho.gmm.vn.sc.repository.sc1.MarketDataRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MarketDataRecordServiceImpl implements MarketDataRecordService {

    private final MarketDataRecordRepository marketDataRecordRepository;

    @Override
    @Transactional(readOnly = true)
    public List<MarketDataRecord> findAll() {
        return marketDataRecordRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MarketDataRecord> findById(String id) {
        return marketDataRecordRepository.findById(id);
    }

    @Override
    public MarketDataRecord create(MarketDataRecord entity) {
        return marketDataRecordRepository.save(entity);
    }

    @Override
    public MarketDataRecord update(String id, MarketDataRecord entity) {
        return marketDataRecordRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        marketDataRecordRepository.deleteById(id);
    }
}
