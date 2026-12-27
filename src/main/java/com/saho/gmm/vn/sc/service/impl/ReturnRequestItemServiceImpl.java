package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ReturnRequestItemService;
import com.saho.gmm.vn.sc.repository.entity.ReturnRequestItem;
import com.saho.gmm.vn.sc.repository.ReturnRequestItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReturnRequestItemServiceImpl implements ReturnRequestItemService {

    private final ReturnRequestItemRepository returnRequestItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ReturnRequestItem> findAll() {
        return returnRequestItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ReturnRequestItem> findById(String id) {
        return returnRequestItemRepository.findById(id);
    }

    @Override
    public ReturnRequestItem create(ReturnRequestItem entity) {
        return returnRequestItemRepository.save(entity);
    }

    @Override
    public ReturnRequestItem update(String id, ReturnRequestItem entity) {
        return returnRequestItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        returnRequestItemRepository.deleteById(id);
    }
}
