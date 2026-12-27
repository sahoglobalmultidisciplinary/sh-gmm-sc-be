package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.StockTransferService;
import com.saho.gmm.vn.sc.repository.entity.sc4.StockTransfer;
import com.saho.gmm.vn.sc.repository.sc4.StockTransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class StockTransferServiceImpl implements StockTransferService {

    private final StockTransferRepository stockTransferRepository;

    @Override
    @Transactional(readOnly = true)
    public List<StockTransfer> findAll() {
        return stockTransferRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<StockTransfer> findById(String id) {
        return stockTransferRepository.findById(id);
    }

    @Override
    public StockTransfer create(StockTransfer entity) {
        return stockTransferRepository.save(entity);
    }

    @Override
    public StockTransfer update(String id, StockTransfer entity) {
        return stockTransferRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        stockTransferRepository.deleteById(id);
    }
}
