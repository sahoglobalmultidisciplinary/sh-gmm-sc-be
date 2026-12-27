package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.WorkOrderStageProgressService;
import com.saho.gmm.vn.sc.repository.entity.WorkOrderStageProgress;
import com.saho.gmm.vn.sc.repository.WorkOrderStageProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkOrderStageProgressServiceImpl implements WorkOrderStageProgressService {

    private final WorkOrderStageProgressRepository workOrderStageProgressRepository;

    @Override
    @Transactional(readOnly = true)
    public List<WorkOrderStageProgress> findAll() {
        return workOrderStageProgressRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkOrderStageProgress> findById(String id) {
        return workOrderStageProgressRepository.findById(id);
    }

    @Override
    public WorkOrderStageProgress create(WorkOrderStageProgress entity) {
        return workOrderStageProgressRepository.save(entity);
    }

    @Override
    public WorkOrderStageProgress update(String id, WorkOrderStageProgress entity) {
        return workOrderStageProgressRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        workOrderStageProgressRepository.deleteById(id);
    }
}
