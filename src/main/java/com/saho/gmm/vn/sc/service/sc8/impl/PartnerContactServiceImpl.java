package com.saho.gmm.vn.sc.service.sc8.impl;

import com.saho.gmm.vn.sc.service.sc8.PartnerContactService;
import com.saho.gmm.vn.sc.repository.entity.sc8.PartnerContact;
import com.saho.gmm.vn.sc.repository.sc8.PartnerContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PartnerContactServiceImpl implements PartnerContactService {

    private final PartnerContactRepository partnerContactRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PartnerContact> findAll() {
        return partnerContactRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PartnerContact> findById(String id) {
        return partnerContactRepository.findById(id);
    }

    @Override
    public PartnerContact create(PartnerContact entity) {
        return partnerContactRepository.save(entity);
    }

    @Override
    public PartnerContact update(String id, PartnerContact entity) {
        return partnerContactRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        partnerContactRepository.deleteById(id);
    }
}
