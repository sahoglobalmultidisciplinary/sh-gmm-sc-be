package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ShiftService;
import com.saho.gmm.vn.sc.repository.entity.Shift;
import com.saho.gmm.vn.sc.repository.ShiftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ShiftServiceImpl implements ShiftService {

    private final ShiftRepository shiftRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Shift> findAll() {
        return shiftRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Shift> findById(String id) {
        return shiftRepository.findById(id);
    }

    @Override
    public Shift create(Shift entity) {
        return shiftRepository.save(entity);
    }

    @Override
    public Shift update(String id, Shift entity) {
        return shiftRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        shiftRepository.deleteById(id);
    }
}
