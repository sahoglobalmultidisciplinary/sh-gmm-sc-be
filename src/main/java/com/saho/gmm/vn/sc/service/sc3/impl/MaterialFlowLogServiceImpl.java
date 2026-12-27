package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.MaterialFlowLogService;
import com.saho.gmm.vn.sc.repository.entity.sc3.MaterialFlowLog;
import com.saho.gmm.vn.sc.repository.sc3.MaterialFlowLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MaterialFlowLogServiceImpl implements MaterialFlowLogService {

    private final MaterialFlowLogRepository materialFlowLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<MaterialFlowLog> findAll() {
        return materialFlowLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialFlowLog> findById(String id) {
        return materialFlowLogRepository.findById(id);
    }

    @Override
    public MaterialFlowLog create(MaterialFlowLog entity) {
        return materialFlowLogRepository.save(entity);
    }

    @Override
    public MaterialFlowLog update(String id, MaterialFlowLog entity) {
        return materialFlowLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        materialFlowLogRepository.deleteById(id);
    }
}
