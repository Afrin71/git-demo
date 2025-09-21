package com.apachia.gitdemo.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    public String createEmployee() {
      return "Employee created successfully !!";
    }
}
