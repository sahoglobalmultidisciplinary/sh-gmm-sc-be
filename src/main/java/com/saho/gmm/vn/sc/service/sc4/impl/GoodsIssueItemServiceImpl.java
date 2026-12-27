package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.GoodsIssueItemService;
import com.saho.gmm.vn.sc.repository.entity.sc4.GoodsIssueItem;
import com.saho.gmm.vn.sc.repository.sc4.GoodsIssueItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class GoodsIssueItemServiceImpl implements GoodsIssueItemService {

    private final GoodsIssueItemRepository goodsIssueItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<GoodsIssueItem> findAll() {
        return goodsIssueItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GoodsIssueItem> findById(String id) {
        return goodsIssueItemRepository.findById(id);
    }

    @Override
    public GoodsIssueItem create(GoodsIssueItem entity) {
        return goodsIssueItemRepository.save(entity);
    }

    @Override
    public GoodsIssueItem update(String id, GoodsIssueItem entity) {
        return goodsIssueItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        goodsIssueItemRepository.deleteById(id);
    }
}
