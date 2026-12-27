package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.SeasonalFactorService;
import com.saho.gmm.vn.sc.repository.entity.sc1.SeasonalFactor;
import com.saho.gmm.vn.sc.repository.sc1.SeasonalFactorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SeasonalFactorServiceImpl implements SeasonalFactorService {

    private final SeasonalFactorRepository seasonalFactorRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SeasonalFactor> findAll() {
        return seasonalFactorRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SeasonalFactor> findById(String id) {
        return seasonalFactorRepository.findById(id);
    }

    @Override
    public SeasonalFactor create(SeasonalFactor entity) {
        return seasonalFactorRepository.save(entity);
    }

    @Override
    public SeasonalFactor update(String id, SeasonalFactor entity) {
        return seasonalFactorRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        seasonalFactorRepository.deleteById(id);
    }
}
