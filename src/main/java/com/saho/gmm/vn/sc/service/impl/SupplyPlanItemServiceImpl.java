package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.SupplyPlanItemService;
import com.saho.gmm.vn.sc.repository.entity.SupplyPlanItem;
import com.saho.gmm.vn.sc.repository.SupplyPlanItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplyPlanItemServiceImpl implements SupplyPlanItemService {

    private final SupplyPlanItemRepository supplyPlanItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplyPlanItem> findAll() {
        return supplyPlanItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplyPlanItem> findById(String id) {
        return supplyPlanItemRepository.findById(id);
    }

    @Override
    public SupplyPlanItem create(SupplyPlanItem entity) {
        return supplyPlanItemRepository.save(entity);
    }

    @Override
    public SupplyPlanItem update(String id, SupplyPlanItem entity) {
        return supplyPlanItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplyPlanItemRepository.deleteById(id);
    }
}
