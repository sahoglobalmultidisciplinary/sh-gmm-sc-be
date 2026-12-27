package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.SalesOrderItemService;
import com.saho.gmm.vn.sc.repository.entity.SalesOrderItem;
import com.saho.gmm.vn.sc.repository.SalesOrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SalesOrderItemServiceImpl implements SalesOrderItemService {

    private final SalesOrderItemRepository salesOrderItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SalesOrderItem> findAll() {
        return salesOrderItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SalesOrderItem> findById(String id) {
        return salesOrderItemRepository.findById(id);
    }

    @Override
    public SalesOrderItem create(SalesOrderItem entity) {
        return salesOrderItemRepository.save(entity);
    }

    @Override
    public SalesOrderItem update(String id, SalesOrderItem entity) {
        return salesOrderItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        salesOrderItemRepository.deleteById(id);
    }
}
