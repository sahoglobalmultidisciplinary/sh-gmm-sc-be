package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Machine;

import java.util.List;
import java.util.Optional;

public interface MachineService {

    List<Machine> findAll();

    Optional<Machine> findById(String id);

    Machine create(Machine entity);

    Machine update(String id, Machine entity);

    void deleteById(String id);
}
