package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.ShipmentService;
import com.saho.gmm.vn.sc.repository.entity.sc5.Shipment;
import com.saho.gmm.vn.sc.repository.sc5.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Shipment> findAll() {
        return shipmentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Shipment> findById(String id) {
        return shipmentRepository.findById(id);
    }

    @Override
    public Shipment create(Shipment entity) {
        return shipmentRepository.save(entity);
    }

    @Override
    public Shipment update(String id, Shipment entity) {
        return shipmentRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        shipmentRepository.deleteById(id);
    }
}
