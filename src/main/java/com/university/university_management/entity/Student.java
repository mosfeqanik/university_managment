package com.university.university_management.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "student")
@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Student{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true)
    private String cellNo;
    @Column(unique = true)
    private String email;
    private int age;
    private String address;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}