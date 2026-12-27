package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.RawMaterialOrderService;
import com.saho.gmm.vn.sc.repository.entity.sc3.RawMaterialOrder;
import com.saho.gmm.vn.sc.repository.sc3.RawMaterialOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RawMaterialOrderServiceImpl implements RawMaterialOrderService {

    private final RawMaterialOrderRepository rawMaterialOrderRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RawMaterialOrder> findAll() {
        return rawMaterialOrderRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RawMaterialOrder> findById(String id) {
        return rawMaterialOrderRepository.findById(id);
    }

    @Override
    public RawMaterialOrder create(RawMaterialOrder entity) {
        return rawMaterialOrderRepository.save(entity);
    }

    @Override
    public RawMaterialOrder update(String id, RawMaterialOrder entity) {
        return rawMaterialOrderRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        rawMaterialOrderRepository.deleteById(id);
    }
}
