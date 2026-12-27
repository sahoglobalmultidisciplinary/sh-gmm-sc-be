package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {

    List<Department> findAll();

    Optional<Department> findById(String id);

    Department create(Department entity);

    Department update(String id, Department entity);

    void deleteById(String id);
}
