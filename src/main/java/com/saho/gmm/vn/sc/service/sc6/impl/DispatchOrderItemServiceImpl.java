package com.saho.gmm.vn.sc.service.sc6.impl;

import com.saho.gmm.vn.sc.service.sc6.DispatchOrderItemService;
import com.saho.gmm.vn.sc.repository.entity.sc6.DispatchOrderItem;
import com.saho.gmm.vn.sc.repository.sc6.DispatchOrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DispatchOrderItemServiceImpl implements DispatchOrderItemService {

    private final DispatchOrderItemRepository dispatchOrderItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DispatchOrderItem> findAll() {
        return dispatchOrderItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DispatchOrderItem> findById(String id) {
        return dispatchOrderItemRepository.findById(id);
    }

    @Override
    public DispatchOrderItem create(DispatchOrderItem entity) {
        return dispatchOrderItemRepository.save(entity);
    }

    @Override
    public DispatchOrderItem update(String id, DispatchOrderItem entity) {
        return dispatchOrderItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        dispatchOrderItemRepository.deleteById(id);
    }
}
