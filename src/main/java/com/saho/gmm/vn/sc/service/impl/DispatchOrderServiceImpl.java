package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.DispatchOrderService;
import com.saho.gmm.vn.sc.repository.entity.DispatchOrder;
import com.saho.gmm.vn.sc.repository.DispatchOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DispatchOrderServiceImpl implements DispatchOrderService {

    private final DispatchOrderRepository dispatchOrderRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DispatchOrder> findAll() {
        return dispatchOrderRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DispatchOrder> findById(String id) {
        return dispatchOrderRepository.findById(id);
    }

    @Override
    public DispatchOrder create(DispatchOrder entity) {
        return dispatchOrderRepository.save(entity);
    }

    @Override
    public DispatchOrder update(String id, DispatchOrder entity) {
        return dispatchOrderRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        dispatchOrderRepository.deleteById(id);
    }
}
