package com.apachia.gitdemo.controller;

import com.apachia.gitdemo.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/createemployee")
    public ResponseEntity<Object> createEmployee() {
        String s = employeeService.createEmployee();
        return  new ResponseEntity<>(s,HttpStatus.CREATED);
    }
}
