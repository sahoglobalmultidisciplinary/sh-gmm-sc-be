package com.saho.gmm.vn.sc.service.sc7.impl;

import com.saho.gmm.vn.sc.service.sc7.ReturnStatusLogService;
import com.saho.gmm.vn.sc.repository.entity.sc7.ReturnStatusLog;
import com.saho.gmm.vn.sc.repository.sc7.ReturnStatusLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReturnStatusLogServiceImpl implements ReturnStatusLogService {

    private final ReturnStatusLogRepository returnStatusLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ReturnStatusLog> findAll() {
        return returnStatusLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ReturnStatusLog> findById(String id) {
        return returnStatusLogRepository.findById(id);
    }

    @Override
    public ReturnStatusLog create(ReturnStatusLog entity) {
        return returnStatusLogRepository.save(entity);
    }

    @Override
    public ReturnStatusLog update(String id, ReturnStatusLog entity) {
        return returnStatusLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        returnStatusLogRepository.deleteById(id);
    }
}
