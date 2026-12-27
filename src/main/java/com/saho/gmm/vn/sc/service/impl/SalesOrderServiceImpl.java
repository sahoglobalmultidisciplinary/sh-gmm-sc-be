package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.SalesOrderService;
import com.saho.gmm.vn.sc.repository.entity.SalesOrder;
import com.saho.gmm.vn.sc.repository.SalesOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SalesOrderServiceImpl implements SalesOrderService {

    private final SalesOrderRepository salesOrderRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SalesOrder> findAll() {
        return salesOrderRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SalesOrder> findById(String id) {
        return salesOrderRepository.findById(id);
    }

    @Override
    public SalesOrder create(SalesOrder entity) {
        return salesOrderRepository.save(entity);
    }

    @Override
    public SalesOrder update(String id, SalesOrder entity) {
        return salesOrderRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        salesOrderRepository.deleteById(id);
    }
}
