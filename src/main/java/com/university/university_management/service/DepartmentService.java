package com.university.university_management.service;

import com.university.university_management.entity.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {

    Optional<Department> getDepartmentById(long id);

    Department save(Department department);

    List<Department> getAll();

    void delete(long d);

    Department update(Department department);
}
