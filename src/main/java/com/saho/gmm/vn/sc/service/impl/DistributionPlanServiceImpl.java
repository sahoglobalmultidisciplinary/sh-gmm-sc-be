package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.DistributionPlanService;
import com.saho.gmm.vn.sc.repository.entity.DistributionPlan;
import com.saho.gmm.vn.sc.repository.DistributionPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DistributionPlanServiceImpl implements DistributionPlanService {

    private final DistributionPlanRepository distributionPlanRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DistributionPlan> findAll() {
        return distributionPlanRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DistributionPlan> findById(String id) {
        return distributionPlanRepository.findById(id);
    }

    @Override
    public DistributionPlan create(DistributionPlan entity) {
        return distributionPlanRepository.save(entity);
    }

    @Override
    public DistributionPlan update(String id, DistributionPlan entity) {
        return distributionPlanRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        distributionPlanRepository.deleteById(id);
    }
}
