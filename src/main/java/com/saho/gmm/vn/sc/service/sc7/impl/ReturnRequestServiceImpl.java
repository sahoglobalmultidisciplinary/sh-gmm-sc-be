package com.saho.gmm.vn.sc.service.sc7.impl;

import com.saho.gmm.vn.sc.service.sc7.ReturnRequestService;
import com.saho.gmm.vn.sc.repository.entity.sc7.ReturnRequest;
import com.saho.gmm.vn.sc.repository.sc7.ReturnRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReturnRequestServiceImpl implements ReturnRequestService {

    private final ReturnRequestRepository returnRequestRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ReturnRequest> findAll() {
        return returnRequestRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ReturnRequest> findById(String id) {
        return returnRequestRepository.findById(id);
    }

    @Override
    public ReturnRequest create(ReturnRequest entity) {
        return returnRequestRepository.save(entity);
    }

    @Override
    public ReturnRequest update(String id, ReturnRequest entity) {
        return returnRequestRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        returnRequestRepository.deleteById(id);
    }
}
