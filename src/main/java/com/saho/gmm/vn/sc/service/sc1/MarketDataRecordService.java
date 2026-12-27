package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.MarketDataRecord;

import java.util.List;
import java.util.Optional;

public interface MarketDataRecordService {

    List<MarketDataRecord> findAll();

    Optional<MarketDataRecord> findById(String id);

    MarketDataRecord create(MarketDataRecord entity);

    MarketDataRecord update(String id, MarketDataRecord entity);

    void deleteById(String id);
}
