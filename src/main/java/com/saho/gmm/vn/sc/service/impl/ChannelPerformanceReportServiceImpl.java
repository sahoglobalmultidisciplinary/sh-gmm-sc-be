package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ChannelPerformanceReportService;
import com.saho.gmm.vn.sc.repository.entity.ChannelPerformanceReport;
import com.saho.gmm.vn.sc.repository.ChannelPerformanceReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ChannelPerformanceReportServiceImpl implements ChannelPerformanceReportService {

    private final ChannelPerformanceReportRepository channelPerformanceReportRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ChannelPerformanceReport> findAll() {
        return channelPerformanceReportRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ChannelPerformanceReport> findById(String id) {
        return channelPerformanceReportRepository.findById(id);
    }

    @Override
    public ChannelPerformanceReport create(ChannelPerformanceReport entity) {
        return channelPerformanceReportRepository.save(entity);
    }

    @Override
    public ChannelPerformanceReport update(String id, ChannelPerformanceReport entity) {
        return channelPerformanceReportRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        channelPerformanceReportRepository.deleteById(id);
    }
}
