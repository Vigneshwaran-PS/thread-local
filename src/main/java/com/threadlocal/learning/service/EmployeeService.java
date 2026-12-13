package com.threadlocal.learning.service;


import com.threadlocal.learning.dto.Employee;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {


    private final EmployeeAysncService employeeAysncService;

    public EmployeeService(EmployeeAysncService employeeAysncService) {
        this.employeeAysncService = employeeAysncService;
    }

    public void test(){
        System.out.println("Service :: " + Employee.getName());
        employeeAysncService.test();
    }

}
