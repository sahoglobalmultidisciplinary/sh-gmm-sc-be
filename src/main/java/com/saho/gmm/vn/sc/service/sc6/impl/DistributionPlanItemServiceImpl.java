package com.saho.gmm.vn.sc.service.sc6.impl;

import com.saho.gmm.vn.sc.service.sc6.DistributionPlanItemService;
import com.saho.gmm.vn.sc.repository.entity.sc6.DistributionPlanItem;
import com.saho.gmm.vn.sc.repository.sc6.DistributionPlanItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DistributionPlanItemServiceImpl implements DistributionPlanItemService {

    private final DistributionPlanItemRepository distributionPlanItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DistributionPlanItem> findAll() {
        return distributionPlanItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DistributionPlanItem> findById(String id) {
        return distributionPlanItemRepository.findById(id);
    }

    @Override
    public DistributionPlanItem create(DistributionPlanItem entity) {
        return distributionPlanItemRepository.save(entity);
    }

    @Override
    public DistributionPlanItem update(String id, DistributionPlanItem entity) {
        return distributionPlanItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        distributionPlanItemRepository.deleteById(id);
    }
}
