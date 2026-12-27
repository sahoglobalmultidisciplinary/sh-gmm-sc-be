package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.RawMaterialService;
import com.saho.gmm.vn.sc.repository.entity.sc3.RawMaterial;
import com.saho.gmm.vn.sc.repository.sc3.RawMaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RawMaterialServiceImpl implements RawMaterialService {

    private final RawMaterialRepository rawMaterialRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RawMaterial> findAll() {
        return rawMaterialRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RawMaterial> findById(String id) {
        return rawMaterialRepository.findById(id);
    }

    @Override
    public RawMaterial create(RawMaterial entity) {
        return rawMaterialRepository.save(entity);
    }

    @Override
    public RawMaterial update(String id, RawMaterial entity) {
        return rawMaterialRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        rawMaterialRepository.deleteById(id);
    }
}
