package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.StockAlertService;
import com.saho.gmm.vn.sc.repository.entity.sc4.StockAlert;
import com.saho.gmm.vn.sc.repository.sc4.StockAlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class StockAlertServiceImpl implements StockAlertService {

    private final StockAlertRepository stockAlertRepository;

    @Override
    @Transactional(readOnly = true)
    public List<StockAlert> findAll() {
        return stockAlertRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<StockAlert> findById(String id) {
        return stockAlertRepository.findById(id);
    }

    @Override
    public StockAlert create(StockAlert entity) {
        return stockAlertRepository.save(entity);
    }

    @Override
    public StockAlert update(String id, StockAlert entity) {
        return stockAlertRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        stockAlertRepository.deleteById(id);
    }
}
