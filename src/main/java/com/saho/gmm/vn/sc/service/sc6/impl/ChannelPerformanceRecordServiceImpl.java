package com.saho.gmm.vn.sc.service.sc6.impl;

import com.saho.gmm.vn.sc.service.sc6.ChannelPerformanceRecordService;
import com.saho.gmm.vn.sc.repository.entity.sc6.ChannelPerformanceRecord;
import com.saho.gmm.vn.sc.repository.sc6.ChannelPerformanceRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ChannelPerformanceRecordServiceImpl implements ChannelPerformanceRecordService {

    private final ChannelPerformanceRecordRepository channelPerformanceRecordRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ChannelPerformanceRecord> findAll() {
        return channelPerformanceRecordRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ChannelPerformanceRecord> findById(String id) {
        return channelPerformanceRecordRepository.findById(id);
    }

    @Override
    public ChannelPerformanceRecord create(ChannelPerformanceRecord entity) {
        return channelPerformanceRecordRepository.save(entity);
    }

    @Override
    public ChannelPerformanceRecord update(String id, ChannelPerformanceRecord entity) {
        return channelPerformanceRecordRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        channelPerformanceRecordRepository.deleteById(id);
    }
}
