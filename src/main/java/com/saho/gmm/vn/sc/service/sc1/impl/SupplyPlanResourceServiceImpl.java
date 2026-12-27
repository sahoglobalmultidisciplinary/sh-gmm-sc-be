package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.SupplyPlanResourceService;
import com.saho.gmm.vn.sc.repository.entity.sc1.SupplyPlanResource;
import com.saho.gmm.vn.sc.repository.sc1.SupplyPlanResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplyPlanResourceServiceImpl implements SupplyPlanResourceService {

    private final SupplyPlanResourceRepository supplyPlanResourceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplyPlanResource> findAll() {
        return supplyPlanResourceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplyPlanResource> findById(String id) {
        return supplyPlanResourceRepository.findById(id);
    }

    @Override
    public SupplyPlanResource create(SupplyPlanResource entity) {
        return supplyPlanResourceRepository.save(entity);
    }

    @Override
    public SupplyPlanResource update(String id, SupplyPlanResource entity) {
        return supplyPlanResourceRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplyPlanResourceRepository.deleteById(id);
    }
}
