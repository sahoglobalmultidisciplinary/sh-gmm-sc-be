package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.ShipmentItemService;
import com.saho.gmm.vn.sc.repository.entity.sc5.ShipmentItem;
import com.saho.gmm.vn.sc.repository.sc5.ShipmentItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ShipmentItemServiceImpl implements ShipmentItemService {

    private final ShipmentItemRepository shipmentItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ShipmentItem> findAll() {
        return shipmentItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ShipmentItem> findById(String id) {
        return shipmentItemRepository.findById(id);
    }

    @Override
    public ShipmentItem create(ShipmentItem entity) {
        return shipmentItemRepository.save(entity);
    }

    @Override
    public ShipmentItem update(String id, ShipmentItem entity) {
        return shipmentItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        shipmentItemRepository.deleteById(id);
    }
}
