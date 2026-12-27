package com.saho.gmm.vn.sc.service.sc6.impl;

import com.saho.gmm.vn.sc.service.sc6.DistributorService;
import com.saho.gmm.vn.sc.repository.entity.sc6.Distributor;
import com.saho.gmm.vn.sc.repository.sc6.DistributorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DistributorServiceImpl implements DistributorService {

    private final DistributorRepository distributorRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Distributor> findAll() {
        return distributorRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Distributor> findById(String id) {
        return distributorRepository.findById(id);
    }

    @Override
    public Distributor create(Distributor entity) {
        return distributorRepository.save(entity);
    }

    @Override
    public Distributor update(String id, Distributor entity) {
        return distributorRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        distributorRepository.deleteById(id);
    }
}
