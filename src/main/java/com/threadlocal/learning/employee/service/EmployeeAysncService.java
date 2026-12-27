package com.threadlocal.learning.employee.service;

import com.threadlocal.learning.employee.dto.Employee;
import org.slf4j.MDC;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmployeeAysncService {

    @Async("employeeExecutor")
//    @Async
    public void test() {

        System.out.println("Async Service Thread: " + Thread.currentThread().getName());

        System.out.println("Async Service Name: " + Employee.getName());

        System.out.println("Async Request Id: " + MDC.get("requestId"));

    }

}
