package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.PartnerDataSyncLogService;
import com.saho.gmm.vn.sc.repository.entity.PartnerDataSyncLog;
import com.saho.gmm.vn.sc.repository.PartnerDataSyncLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PartnerDataSyncLogServiceImpl implements PartnerDataSyncLogService {

    private final PartnerDataSyncLogRepository partnerDataSyncLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PartnerDataSyncLog> findAll() {
        return partnerDataSyncLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PartnerDataSyncLog> findById(String id) {
        return partnerDataSyncLogRepository.findById(id);
    }

    @Override
    public PartnerDataSyncLog create(PartnerDataSyncLog entity) {
        return partnerDataSyncLogRepository.save(entity);
    }

    @Override
    public PartnerDataSyncLog update(String id, PartnerDataSyncLog entity) {
        return partnerDataSyncLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        partnerDataSyncLogRepository.deleteById(id);
    }
}
