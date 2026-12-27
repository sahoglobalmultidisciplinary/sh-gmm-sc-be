package com.saho.gmm.vn.sc.service.sc7.impl;

import com.saho.gmm.vn.sc.service.sc7.SalesChannelConfigService;
import com.saho.gmm.vn.sc.repository.entity.sc7.SalesChannelConfig;
import com.saho.gmm.vn.sc.repository.sc7.SalesChannelConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SalesChannelConfigServiceImpl implements SalesChannelConfigService {

    private final SalesChannelConfigRepository salesChannelConfigRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SalesChannelConfig> findAll() {
        return salesChannelConfigRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SalesChannelConfig> findById(String id) {
        return salesChannelConfigRepository.findById(id);
    }

    @Override
    public SalesChannelConfig create(SalesChannelConfig entity) {
        return salesChannelConfigRepository.save(entity);
    }

    @Override
    public SalesChannelConfig update(String id, SalesChannelConfig entity) {
        return salesChannelConfigRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        salesChannelConfigRepository.deleteById(id);
    }
}
