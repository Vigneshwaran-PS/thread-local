package com.threadlocal.learning.employee.controller;

import com.threadlocal.learning.employee.dto.Employee;
import com.threadlocal.learning.employee.service.EmployeeService;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/emp")
public class EmployeeController {


    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<?> test(){
        System.out.println("Controller : " + Employee.getName());
        System.out.println("Controller reqId :: " + MDC.get("requestId"));
        employeeService.test();
        return ResponseEntity.ok("success");
    }
}
