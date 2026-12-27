package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.ForecastModelService;
import com.saho.gmm.vn.sc.repository.entity.sc1.ForecastModel;
import com.saho.gmm.vn.sc.repository.sc1.ForecastModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ForecastModelServiceImpl implements ForecastModelService {

    private final ForecastModelRepository forecastModelRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ForecastModel> findAll() {
        return forecastModelRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ForecastModel> findById(String id) {
        return forecastModelRepository.findById(id);
    }

    @Override
    public ForecastModel create(ForecastModel entity) {
        return forecastModelRepository.save(entity);
    }

    @Override
    public ForecastModel update(String id, ForecastModel entity) {
        return forecastModelRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        forecastModelRepository.deleteById(id);
    }
}
