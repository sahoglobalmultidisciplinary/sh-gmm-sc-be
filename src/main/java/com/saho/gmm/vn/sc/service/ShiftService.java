package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Shift;

import java.util.List;
import java.util.Optional;

public interface ShiftService {

    List<Shift> findAll();

    Optional<Shift> findById(String id);

    Shift create(Shift entity);

    Shift update(String id, Shift entity);

    void deleteById(String id);
}
