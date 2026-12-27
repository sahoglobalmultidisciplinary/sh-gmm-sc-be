package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ContractDocumentService;
import com.saho.gmm.vn.sc.repository.entity.ContractDocument;
import com.saho.gmm.vn.sc.repository.ContractDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ContractDocumentServiceImpl implements ContractDocumentService {

    private final ContractDocumentRepository contractDocumentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ContractDocument> findAll() {
        return contractDocumentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ContractDocument> findById(String id) {
        return contractDocumentRepository.findById(id);
    }

    @Override
    public ContractDocument create(ContractDocument entity) {
        return contractDocumentRepository.save(entity);
    }

    @Override
    public ContractDocument update(String id, ContractDocument entity) {
        return contractDocumentRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        contractDocumentRepository.deleteById(id);
    }
}
