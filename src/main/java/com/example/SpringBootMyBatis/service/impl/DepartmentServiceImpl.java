package com.example.SpringBootMyBatis.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.SpringBootMyBatis.mapper.DepartmentMapper;
import com.example.SpringBootMyBatis.model.Department;
import com.example.SpringBootMyBatis.service.DepartmentService;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department> implements DepartmentService {
}
