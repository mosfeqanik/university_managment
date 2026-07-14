package com.university.university_management.restcontroller;

import com.university.university_management.entity.Department;
import com.university.university_management.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("all")
    public ResponseEntity<List<Department>> getAllDepartments() {
        List<Department> departmentList = departmentService.getAll();
        return new ResponseEntity<>(departmentList, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        Department saveDep = departmentService.save(department);
        return new ResponseEntity<>(saveDep, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable("id") Integer id) {
        Department department = departmentService.getDepartmentById(id).orElseThrow(() -> new RuntimeException("Department Not Found"));
        return ResponseEntity.ok(department);
    }

    @PutMapping("{id}")
    public ResponseEntity<Department> updateDepartmentById(@PathVariable("id") long id, @RequestBody Department department) {
        department.setId((int) id);
        Department saveDep = departmentService.save(department);
        return ResponseEntity.ok(department);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteDepartmentById(@PathVariable("id") long id) {
        departmentService.delete(id);
        return ResponseEntity.ok("Department is deleted");
    }

}
