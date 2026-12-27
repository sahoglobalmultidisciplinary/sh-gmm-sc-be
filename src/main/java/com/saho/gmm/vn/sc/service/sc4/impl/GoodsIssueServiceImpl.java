package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.GoodsIssueService;
import com.saho.gmm.vn.sc.repository.entity.sc4.GoodsIssue;
import com.saho.gmm.vn.sc.repository.sc4.GoodsIssueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class GoodsIssueServiceImpl implements GoodsIssueService {

    private final GoodsIssueRepository goodsIssueRepository;

    @Override
    @Transactional(readOnly = true)
    public List<GoodsIssue> findAll() {
        return goodsIssueRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GoodsIssue> findById(String id) {
        return goodsIssueRepository.findById(id);
    }

    @Override
    public GoodsIssue create(GoodsIssue entity) {
        return goodsIssueRepository.save(entity);
    }

    @Override
    public GoodsIssue update(String id, GoodsIssue entity) {
        return goodsIssueRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        goodsIssueRepository.deleteById(id);
    }
}
