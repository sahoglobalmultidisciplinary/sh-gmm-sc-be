package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.GoodsReceiptItemService;
import com.saho.gmm.vn.sc.repository.entity.sc4.GoodsReceiptItem;
import com.saho.gmm.vn.sc.repository.sc4.GoodsReceiptItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class GoodsReceiptItemServiceImpl implements GoodsReceiptItemService {

    private final GoodsReceiptItemRepository goodsReceiptItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<GoodsReceiptItem> findAll() {
        return goodsReceiptItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GoodsReceiptItem> findById(String id) {
        return goodsReceiptItemRepository.findById(id);
    }

    @Override
    public GoodsReceiptItem create(GoodsReceiptItem entity) {
        return goodsReceiptItemRepository.save(entity);
    }

    @Override
    public GoodsReceiptItem update(String id, GoodsReceiptItem entity) {
        return goodsReceiptItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        goodsReceiptItemRepository.deleteById(id);
    }
}
