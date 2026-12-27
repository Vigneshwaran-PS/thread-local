package com.threadlocal.learning.employee.service;


import com.threadlocal.learning.employee.dto.Employee;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {


    private final EmployeeAysncService employeeAysncService;

    public EmployeeService(EmployeeAysncService employeeAysncService) {
        this.employeeAysncService = employeeAysncService;
    }

    public void test(){
        System.out.println("Service :: " + Employee.getName());
        System.out.println("Service reqId :: " + MDC.get("requestId"));
        employeeAysncService.test();
    }

}
