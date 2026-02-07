package com.department.Controller;

import com.department.Entity.Department;
import com.department.Service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DepartmentController {

    @Autowired
    private DepartmentService deptService;

    @GetMapping("/testDept")
    public String testDepartmentController(){
        return "Hello Department!";
    }

    @GetMapping("/departments")
    public List<Department> getDepartments(){
        return deptService.getDepartments();
    }
}
