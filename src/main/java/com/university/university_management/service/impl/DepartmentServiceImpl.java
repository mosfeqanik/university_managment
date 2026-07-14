package com.university.university_management.service.impl;

import com.university.university_management.entity.Department;
import com.university.university_management.repository.DepartmentRepository;
import com.university.university_management.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Optional<Department> getDepartmentById(long id) {
        return departmentRepository.findById(id);
    }

    @Override
    public Department save(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    @Override
    public void delete(long d) {
        departmentRepository.deleteById(d);
    }

    @Override
    public Department update(Department department) {
        return departmentRepository.save(department);

    }
}
