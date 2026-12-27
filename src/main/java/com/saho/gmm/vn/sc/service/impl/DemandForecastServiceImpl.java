package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.DemandForecastService;
import com.saho.gmm.vn.sc.repository.entity.DemandForecast;
import com.saho.gmm.vn.sc.repository.DemandForecastRepository;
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
