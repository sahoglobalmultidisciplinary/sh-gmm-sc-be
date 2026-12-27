package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.GoodsReceiptService;
import com.saho.gmm.vn.sc.repository.entity.GoodsReceipt;
import com.saho.gmm.vn.sc.repository.GoodsReceiptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class GoodsReceiptServiceImpl implements GoodsReceiptService {

    private final GoodsReceiptRepository goodsReceiptRepository;

    @Override
    @Transactional(readOnly = true)
    public List<GoodsReceipt> findAll() {
        return goodsReceiptRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GoodsReceipt> findById(String id) {
        return goodsReceiptRepository.findById(id);
    }

    @Override
    public GoodsReceipt create(GoodsReceipt entity) {
        return goodsReceiptRepository.save(entity);
    }

    @Override
    public GoodsReceipt update(String id, GoodsReceipt entity) {
        return goodsReceiptRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        goodsReceiptRepository.deleteById(id);
    }
}
