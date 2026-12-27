package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.MachineMaintenanceScheduleService;
import com.saho.gmm.vn.sc.repository.entity.sc3.MachineMaintenanceSchedule;
import com.saho.gmm.vn.sc.repository.sc3.MachineMaintenanceScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MachineMaintenanceScheduleServiceImpl implements MachineMaintenanceScheduleService {

    private final MachineMaintenanceScheduleRepository machineMaintenanceScheduleRepository;

    @Override
    @Transactional(readOnly = true)
    public List<MachineMaintenanceSchedule> findAll() {
        return machineMaintenanceScheduleRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MachineMaintenanceSchedule> findById(String id) {
        return machineMaintenanceScheduleRepository.findById(id);
    }

    @Override
    public MachineMaintenanceSchedule create(MachineMaintenanceSchedule entity) {
        return machineMaintenanceScheduleRepository.save(entity);
    }

    @Override
    public MachineMaintenanceSchedule update(String id, MachineMaintenanceSchedule entity) {
        return machineMaintenanceScheduleRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        machineMaintenanceScheduleRepository.deleteById(id);
    }
}
