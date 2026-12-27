package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.RfidBarcodeScanLogService;
import com.saho.gmm.vn.sc.repository.entity.RfidBarcodeScanLog;
import com.saho.gmm.vn.sc.repository.RfidBarcodeScanLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RfidBarcodeScanLogServiceImpl implements RfidBarcodeScanLogService {

    private final RfidBarcodeScanLogRepository rfidBarcodeScanLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RfidBarcodeScanLog> findAll() {
        return rfidBarcodeScanLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RfidBarcodeScanLog> findById(String id) {
        return rfidBarcodeScanLogRepository.findById(id);
    }

    @Override
    public RfidBarcodeScanLog create(RfidBarcodeScanLog entity) {
        return rfidBarcodeScanLogRepository.save(entity);
    }

    @Override
    public RfidBarcodeScanLog update(String id, RfidBarcodeScanLog entity) {
        return rfidBarcodeScanLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        rfidBarcodeScanLogRepository.deleteById(id);
    }
}
