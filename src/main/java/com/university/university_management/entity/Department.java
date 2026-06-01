package com.university.university_management.entity;

import jakarta.persistence.*;

import java.util.List;
@Entity
@Table(name = "department")
public class Department {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String departmentCode;


    @OneToMany(mappedBy = "departments")
    private List<Student> students;


}
