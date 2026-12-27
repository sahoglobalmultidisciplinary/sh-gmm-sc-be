package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.ShipmentStatusLogService;
import com.saho.gmm.vn.sc.repository.entity.sc5.ShipmentStatusLog;
import com.saho.gmm.vn.sc.repository.sc5.ShipmentStatusLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ShipmentStatusLogServiceImpl implements ShipmentStatusLogService {

    private final ShipmentStatusLogRepository shipmentStatusLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ShipmentStatusLog> findAll() {
        return shipmentStatusLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ShipmentStatusLog> findById(String id) {
        return shipmentStatusLogRepository.findById(id);
    }

    @Override
    public ShipmentStatusLog create(ShipmentStatusLog entity) {
        return shipmentStatusLogRepository.save(entity);
    }

    @Override
    public ShipmentStatusLog update(String id, ShipmentStatusLog entity) {
        return shipmentStatusLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        shipmentStatusLogRepository.deleteById(id);
    }
}
