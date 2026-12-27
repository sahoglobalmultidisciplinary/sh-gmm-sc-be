package com.saho.gmm.vn.sc.service.sc8.impl;

import com.saho.gmm.vn.sc.service.sc8.SharedDocumentService;
import com.saho.gmm.vn.sc.repository.entity.sc8.SharedDocument;
import com.saho.gmm.vn.sc.repository.sc8.SharedDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SharedDocumentServiceImpl implements SharedDocumentService {

    private final SharedDocumentRepository sharedDocumentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SharedDocument> findAll() {
        return sharedDocumentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SharedDocument> findById(String id) {
        return sharedDocumentRepository.findById(id);
    }

    @Override
    public SharedDocument create(SharedDocument entity) {
        return sharedDocumentRepository.save(entity);
    }

    @Override
    public SharedDocument update(String id, SharedDocument entity) {
        return sharedDocumentRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        sharedDocumentRepository.deleteById(id);
    }
}
