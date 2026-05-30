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
    private StudentService studentService;


    @PostMapping("/add")
    public Student saveStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }
    @GetMapping("/all")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }
    @DeleteMapping("{id}")
    public void deleteStudents(@PathVariable long id){
        studentService.deleteStudent(id);
    }
    @PutMapping()
    public Student updateStudent(@RequestBody Student student) {
        return studentService.update(student);
    }

}
