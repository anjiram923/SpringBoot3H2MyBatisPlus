package com.example.SpringBootMyBatis.controller;

import com.example.SpringBootMyBatis.model.Employee;
import com.example.SpringBootMyBatis.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    EmployeeService employeeService;

    @GetMapping("/")
    public List<Employee> getAllEmployees(){
        return employeeService.list();
    }

    @GetMapping("/id")
    public Employee getEmployeeById(Long id){
        return employeeService.getById(id);
    }

    @PostMapping("/")
    public Employee createEmployee(@RequestBody Employee employee){
        employeeService.save(employee);
        return employee;
    }

    @PutMapping("/")
    public Employee updateEmployee(@RequestBody Employee employee){
        employeeService.updateById(employee);
        return employee;
    }

    @DeleteMapping("/id")
    public void deleteEmployee(Long id) {
        employeeService.removeById(id);
    }

}
