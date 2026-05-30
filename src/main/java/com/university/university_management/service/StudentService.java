package com.university.university_management.service;

import com.university.university_management.entity.Student;

import java.util.List;

public interface StudentService {
    Student addStudent(Student student);
    List<Student> getAllStudents();
    Student findStudent(Long id);
    Student update(Student student);
    void deleteStudent(Long id);

}
