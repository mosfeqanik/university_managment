package com.university.university_management.restcontroller;

import com.university.university_management.entity.Student;
import com.university.university_management.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/student")
public class StudentController {

    @Autowired
    private StudentService studentServiceImpl;

    @PostMapping()
    public Student saveStudent(@RequestBody Student student){
        return studentServiceImpl.addStudent(student);
    }
    @GetMapping()
    public List<Student> getAllStudents(){
        return studentServiceImpl.getAllStudents();
    }
    @DeleteMapping("{id}")
    public void deleteStudents(@PathVariable long id){
        studentServiceImpl.deleteStudent(id);
    }


}
