package com.university.university_management.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Student{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @Column(unique = true)
    private String cellNo;
    @Column(unique = true)
    private String email;
    private int age;
    private String address;

}