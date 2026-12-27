package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {

    List<Department> findAll();

    Optional<Department> findById(String id);

    Department create(Department entity);

    Department update(String id, Department entity);

    void deleteById(String id);
}
