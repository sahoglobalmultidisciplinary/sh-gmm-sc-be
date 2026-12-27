package com.saho.gmm.vn.sc.service.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.ChannelPerformanceReport;

import java.util.List;
import java.util.Optional;

public interface ChannelPerformanceReportService {

    List<ChannelPerformanceReport> findAll();

    Optional<ChannelPerformanceReport> findById(String id);

    ChannelPerformanceReport create(ChannelPerformanceReport entity);

    ChannelPerformanceReport update(String id, ChannelPerformanceReport entity);

    void deleteById(String id);
}
