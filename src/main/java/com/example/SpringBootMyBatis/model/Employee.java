package com.example.SpringBootMyBatis.model;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;

@Data
@TableName("employee")
@Setter
@Getter
public class Employee {
    private Long id;
    private String name;
    private String email;
    private Long departmentId;

    // Getters and setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public Long getDepartmentId(){
        return departmentId;
    }
    public void setDepartmentId(Long departmentId){
        this.departmentId = departmentId;
    }


}
