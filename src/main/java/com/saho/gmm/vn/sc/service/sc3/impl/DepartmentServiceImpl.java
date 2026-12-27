package com.saho.gmm.vn.sc.service.sc3.impl;

import com.saho.gmm.vn.sc.service.sc3.DepartmentService;
import com.saho.gmm.vn.sc.repository.entity.sc3.Department;
import com.saho.gmm.vn.sc.repository.sc3.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Department> findById(String id) {
        return departmentRepository.findById(id);
    }

    @Override
    public Department create(Department entity) {
        return departmentRepository.save(entity);
    }

    @Override
    public Department update(String id, Department entity) {
        return departmentRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        departmentRepository.deleteById(id);
    }
}
