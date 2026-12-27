package com.saho.gmm.vn.sc.service.sc10.impl;

import com.saho.gmm.vn.sc.service.sc10.RiskDataSourceService;
import com.saho.gmm.vn.sc.repository.entity.sc10.RiskDataSource;
import com.saho.gmm.vn.sc.repository.sc10.RiskDataSourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RiskDataSourceServiceImpl implements RiskDataSourceService {

    private final RiskDataSourceRepository riskDataSourceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RiskDataSource> findAll() {
        return riskDataSourceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RiskDataSource> findById(String id) {
        return riskDataSourceRepository.findById(id);
    }

    @Override
    public RiskDataSource create(RiskDataSource entity) {
        return riskDataSourceRepository.save(entity);
    }

    @Override
    public RiskDataSource update(String id, RiskDataSource entity) {
        return riskDataSourceRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        riskDataSourceRepository.deleteById(id);
    }
}
