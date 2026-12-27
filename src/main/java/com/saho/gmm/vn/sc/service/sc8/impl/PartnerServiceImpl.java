package com.saho.gmm.vn.sc.service.sc8.impl;

import com.saho.gmm.vn.sc.service.sc8.PartnerService;
import com.saho.gmm.vn.sc.repository.entity.sc8.Partner;
import com.saho.gmm.vn.sc.repository.sc8.PartnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PartnerServiceImpl implements PartnerService {

    private final PartnerRepository partnerRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Partner> findAll() {
        return partnerRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Partner> findById(String id) {
        return partnerRepository.findById(id);
    }

    @Override
    public Partner create(Partner entity) {
        return partnerRepository.save(entity);
    }

    @Override
    public Partner update(String id, Partner entity) {
        return partnerRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        partnerRepository.deleteById(id);
    }
}
