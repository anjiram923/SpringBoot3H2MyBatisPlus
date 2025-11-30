package com.example.SpringBootMyBatis.controller;

import com.example.SpringBootMyBatis.model.Department;
import com.example.SpringBootMyBatis.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    DepartmentService departmentService;

    @GetMapping("/")
    public List<Department> getAllDepartments(){
        return departmentService.list();
    }

    @GetMapping("/id")
    public Department getDepartmentById(Long id){
        return departmentService.getById(id);
    }

    @PostMapping("/")
    public Department createDepartment(@RequestBody  Department department){
        departmentService.save(department);
        return department;
    }

    @PutMapping("/")
    public Department updateDepartment(@RequestBody  Department department){
        departmentService.updateById(department);
        return department;
    }

    @DeleteMapping("/id")
    public void deleteDepartment(Long id) {
        departmentService.removeById(id);
    }
}
