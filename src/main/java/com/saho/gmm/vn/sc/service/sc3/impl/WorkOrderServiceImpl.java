package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.WorkOrderService;
import com.saho.gmm.vn.sc.repository.entity.sc3.WorkOrder;
import com.saho.gmm.vn.sc.repository.sc3.WorkOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkOrderServiceImpl implements WorkOrderService {

    private final WorkOrderRepository workOrderRepository;

    @Override
    @Transactional(readOnly = true)
    public List<WorkOrder> findAll() {
        return workOrderRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkOrder> findById(String id) {
        return workOrderRepository.findById(id);
    }

    @Override
    public WorkOrder create(WorkOrder entity) {
        return workOrderRepository.save(entity);
    }

    @Override
    public WorkOrder update(String id, WorkOrder entity) {
        return workOrderRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        workOrderRepository.deleteById(id);
    }
}
