package com.saho.gmm.vn.sc.service.sc8.impl;

import com.saho.gmm.vn.sc.service.sc8.PartnerCertificationService;
import com.saho.gmm.vn.sc.repository.entity.sc8.PartnerCertification;
import com.saho.gmm.vn.sc.repository.sc8.PartnerCertificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PartnerCertificationServiceImpl implements PartnerCertificationService {

    private final PartnerCertificationRepository partnerCertificationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PartnerCertification> findAll() {
        return partnerCertificationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PartnerCertification> findById(String id) {
        return partnerCertificationRepository.findById(id);
    }

    @Override
    public PartnerCertification create(PartnerCertification entity) {
        return partnerCertificationRepository.save(entity);
    }

    @Override
    public PartnerCertification update(String id, PartnerCertification entity) {
        return partnerCertificationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        partnerCertificationRepository.deleteById(id);
    }
}
