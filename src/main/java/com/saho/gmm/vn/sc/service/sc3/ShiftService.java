package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.Shift;

import java.util.List;
import java.util.Optional;

public interface ShiftService {

    List<Shift> findAll();

    Optional<Shift> findById(String id);

    Shift create(Shift entity);

    Shift update(String id, Shift entity);

    void deleteById(String id);
}
