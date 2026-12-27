package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.PoDeliveryTrackingService;
import com.saho.gmm.vn.sc.repository.entity.sc2.PoDeliveryTracking;
import com.saho.gmm.vn.sc.repository.sc2.PoDeliveryTrackingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PoDeliveryTrackingServiceImpl implements PoDeliveryTrackingService {

    private final PoDeliveryTrackingRepository poDeliveryTrackingRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PoDeliveryTracking> findAll() {
        return poDeliveryTrackingRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PoDeliveryTracking> findById(String id) {
        return poDeliveryTrackingRepository.findById(id);
    }

    @Override
    public PoDeliveryTracking create(PoDeliveryTracking entity) {
        return poDeliveryTrackingRepository.save(entity);
    }

    @Override
    public PoDeliveryTracking update(String id, PoDeliveryTracking entity) {
        return poDeliveryTrackingRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        poDeliveryTrackingRepository.deleteById(id);
    }
}
