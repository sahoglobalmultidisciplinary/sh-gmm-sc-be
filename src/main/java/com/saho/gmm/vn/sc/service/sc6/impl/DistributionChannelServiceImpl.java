package com.saho.gmm.vn.sc.service.sc6.impl;

import com.saho.gmm.vn.sc.service.sc6.DistributionChannelService;
import com.saho.gmm.vn.sc.repository.entity.sc6.DistributionChannel;
import com.saho.gmm.vn.sc.repository.sc6.DistributionChannelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DistributionChannelServiceImpl implements DistributionChannelService {

    private final DistributionChannelRepository distributionChannelRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DistributionChannel> findAll() {
        return distributionChannelRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DistributionChannel> findById(String id) {
        return distributionChannelRepository.findById(id);
    }

    @Override
    public DistributionChannel create(DistributionChannel entity) {
        return distributionChannelRepository.save(entity);
    }

    @Override
    public DistributionChannel update(String id, DistributionChannel entity) {
        return distributionChannelRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        distributionChannelRepository.deleteById(id);
    }
}
