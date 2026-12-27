package com.saho.gmm.vn.sc.service.sc7.impl;

import com.saho.gmm.vn.sc.service.sc7.SalesChannelService;
import com.saho.gmm.vn.sc.repository.entity.sc7.SalesChannel;
import com.saho.gmm.vn.sc.repository.sc7.SalesChannelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SalesChannelServiceImpl implements SalesChannelService {

    private final SalesChannelRepository salesChannelRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SalesChannel> findAll() {
        return salesChannelRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SalesChannel> findById(String id) {
        return salesChannelRepository.findById(id);
    }

    @Override
    public SalesChannel create(SalesChannel entity) {
        return salesChannelRepository.save(entity);
    }

    @Override
    public SalesChannel update(String id, SalesChannel entity) {
        return salesChannelRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        salesChannelRepository.deleteById(id);
    }
}
