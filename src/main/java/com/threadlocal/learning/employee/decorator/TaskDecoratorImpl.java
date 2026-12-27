package com.threadlocal.learning.employee.decorator;

import com.threadlocal.learning.employee.dto.Employee;
import org.slf4j.MDC;
import org.springframework.core.task.TaskDecorator;

import java.util.HashMap;
import java.util.Map;

public class TaskDecoratorImpl implements TaskDecorator {


    @Override
    public Runnable decorate(Runnable runnable) {


        String name = Employee.getName();
        String requestId = MDC.get("requestId");

        System.out.println("Decorator Caller Thread: " + Thread.currentThread().getName());

        System.out.println("Captured Name: " + name);
        System.out.println("Captured ReqId: " + requestId);

        return () -> {

            try {

                Map<String,String> map = new HashMap<>();
                map.put("requestId",requestId);

                Employee.setName(name);
                MDC.setContextMap(map);

                System.out.println("Decorator Worker Thread: " + Thread.currentThread().getName());

                runnable.run();

            } finally {
                Employee.clear();
                MDC.remove("requestId");
            }
        };
    }
}
