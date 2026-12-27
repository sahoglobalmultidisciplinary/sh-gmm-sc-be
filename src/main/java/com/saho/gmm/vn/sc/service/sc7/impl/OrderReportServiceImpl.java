package com.saho.gmm.vn.sc.service.sc7.impl;

import com.saho.gmm.vn.sc.service.sc7.OrderReportService;
import com.saho.gmm.vn.sc.repository.entity.sc7.OrderReport;
import com.saho.gmm.vn.sc.repository.sc7.OrderReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderReportServiceImpl implements OrderReportService {

    private final OrderReportRepository orderReportRepository;

    @Override
    @Transactional(readOnly = true)
    public List<OrderReport> findAll() {
        return orderReportRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OrderReport> findById(String id) {
        return orderReportRepository.findById(id);
    }

    @Override
    public OrderReport create(OrderReport entity) {
        return orderReportRepository.save(entity);
    }

    @Override
    public OrderReport update(String id, OrderReport entity) {
        return orderReportRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        orderReportRepository.deleteById(id);
    }
}
