package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.DeliveryRouteStopService;
import com.saho.gmm.vn.sc.repository.entity.sc5.DeliveryRouteStop;
import com.saho.gmm.vn.sc.repository.sc5.DeliveryRouteStopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryRouteStopServiceImpl implements DeliveryRouteStopService {

    private final DeliveryRouteStopRepository deliveryRouteStopRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryRouteStop> findAll() {
        return deliveryRouteStopRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DeliveryRouteStop> findById(String id) {
        return deliveryRouteStopRepository.findById(id);
    }

    @Override
    public DeliveryRouteStop create(DeliveryRouteStop entity) {
        return deliveryRouteStopRepository.save(entity);
    }

    @Override
    public DeliveryRouteStop update(String id, DeliveryRouteStop entity) {
        return deliveryRouteStopRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        deliveryRouteStopRepository.deleteById(id);
    }
}
