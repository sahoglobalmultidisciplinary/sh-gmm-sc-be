package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.DeliveryRouteService;
import com.saho.gmm.vn.sc.repository.entity.sc5.DeliveryRoute;
import com.saho.gmm.vn.sc.repository.sc5.DeliveryRouteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryRouteServiceImpl implements DeliveryRouteService {

    private final DeliveryRouteRepository deliveryRouteRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryRoute> findAll() {
        return deliveryRouteRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DeliveryRoute> findById(String id) {
        return deliveryRouteRepository.findById(id);
    }

    @Override
    public DeliveryRoute create(DeliveryRoute entity) {
        return deliveryRouteRepository.save(entity);
    }

    @Override
    public DeliveryRoute update(String id, DeliveryRoute entity) {
        return deliveryRouteRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        deliveryRouteRepository.deleteById(id);
    }
}
