package com.saho.gmm.vn.sc.service.sc9.impl;

import com.saho.gmm.vn.sc.service.sc9.CostRecordService;
import com.saho.gmm.vn.sc.repository.entity.sc9.CostRecord;
import com.saho.gmm.vn.sc.repository.sc9.CostRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CostRecordServiceImpl implements CostRecordService {

    private final CostRecordRepository costRecordRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CostRecord> findAll() {
        return costRecordRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CostRecord> findById(String id) {
        return costRecordRepository.findById(id);
    }

    @Override
    public CostRecord create(CostRecord entity) {
        return costRecordRepository.save(entity);
    }

    @Override
    public CostRecord update(String id, CostRecord entity) {
        return costRecordRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        costRecordRepository.deleteById(id);
    }
}
