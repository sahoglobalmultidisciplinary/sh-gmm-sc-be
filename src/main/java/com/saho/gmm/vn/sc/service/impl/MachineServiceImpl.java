package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.MachineService;
import com.saho.gmm.vn.sc.repository.entity.Machine;
import com.saho.gmm.vn.sc.repository.MachineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MachineServiceImpl implements MachineService {

    private final MachineRepository machineRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Machine> findAll() {
        return machineRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Machine> findById(String id) {
        return machineRepository.findById(id);
    }

    @Override
    public Machine create(Machine entity) {
        return machineRepository.save(entity);
    }

    @Override
    public Machine update(String id, Machine entity) {
        return machineRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        machineRepository.deleteById(id);
    }
}
