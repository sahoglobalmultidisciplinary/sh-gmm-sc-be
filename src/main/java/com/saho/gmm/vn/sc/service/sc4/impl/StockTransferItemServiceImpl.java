package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.StockTransferItemService;
import com.saho.gmm.vn.sc.repository.entity.sc4.StockTransferItem;
import com.saho.gmm.vn.sc.repository.sc4.StockTransferItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class StockTransferItemServiceImpl implements StockTransferItemService {

    private final StockTransferItemRepository stockTransferItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<StockTransferItem> findAll() {
        return stockTransferItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<StockTransferItem> findById(String id) {
        return stockTransferItemRepository.findById(id);
    }

    @Override
    public StockTransferItem create(StockTransferItem entity) {
        return stockTransferItemRepository.save(entity);
    }

    @Override
    public StockTransferItem update(String id, StockTransferItem entity) {
        return stockTransferItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        stockTransferItemRepository.deleteById(id);
    }
}
