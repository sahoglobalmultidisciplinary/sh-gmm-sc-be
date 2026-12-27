package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.DemandForecastService;
import com.saho.gmm.vn.sc.repository.entity.sc1.DemandForecast;
import com.saho.gmm.vn.sc.repository.sc1.DemandForecastRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DemandForecastServiceImpl implements DemandForecastService {

    private final DemandForecastRepository demandForecastRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DemandForecast> findAll() {
        return demandForecastRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DemandForecast> findById(String id) {
        return demandForecastRepository.findById(id);
    }

    @Override
    public DemandForecast create(DemandForecast entity) {
        return demandForecastRepository.save(entity);
    }

    @Override
    public DemandForecast update(String id, DemandForecast entity) {
        return demandForecastRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        demandForecastRepository.deleteById(id);
    }
}
