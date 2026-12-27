package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.PartnerInteractionLogService;
import com.saho.gmm.vn.sc.repository.entity.PartnerInteractionLog;
import com.saho.gmm.vn.sc.repository.PartnerInteractionLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PartnerInteractionLogServiceImpl implements PartnerInteractionLogService {

    private final PartnerInteractionLogRepository partnerInteractionLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PartnerInteractionLog> findAll() {
        return partnerInteractionLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PartnerInteractionLog> findById(String id) {
        return partnerInteractionLogRepository.findById(id);
    }

    @Override
    public PartnerInteractionLog create(PartnerInteractionLog entity) {
        return partnerInteractionLogRepository.save(entity);
    }

    @Override
    public PartnerInteractionLog update(String id, PartnerInteractionLog entity) {
        return partnerInteractionLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        partnerInteractionLogRepository.deleteById(id);
    }
}
