package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.EmployeeService;
import com.saho.gmm.vn.sc.repository.entity.Employee;
import com.saho.gmm.vn.sc.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Employee> findById(String id) {
        return employeeRepository.findById(id);
    }

    @Override
    public Employee create(Employee entity) {
        return employeeRepository.save(entity);
    }

    @Override
    public Employee update(String id, Employee entity) {
        return employeeRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        employeeRepository.deleteById(id);
    }
}
