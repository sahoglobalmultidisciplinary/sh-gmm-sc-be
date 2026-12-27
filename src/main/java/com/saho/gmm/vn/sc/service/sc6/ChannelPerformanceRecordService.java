package com.saho.gmm.vn.sc.service.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.ChannelPerformanceRecord;

import java.util.List;
import java.util.Optional;

public interface ChannelPerformanceRecordService {

    List<ChannelPerformanceRecord> findAll();

    Optional<ChannelPerformanceRecord> findById(String id);

    ChannelPerformanceRecord create(ChannelPerformanceRecord entity);

    ChannelPerformanceRecord update(String id, ChannelPerformanceRecord entity);

    void deleteById(String id);
}
