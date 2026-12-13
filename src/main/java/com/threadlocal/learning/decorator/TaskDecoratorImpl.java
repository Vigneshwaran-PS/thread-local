package com.threadlocal.learning.decorator;

import com.threadlocal.learning.dto.Employee;
import org.springframework.core.task.TaskDecorator;
import org.springframework.stereotype.Component;

public class TaskDecoratorImpl implements TaskDecorator {


    @Override
    public Runnable decorate(Runnable runnable) {


        String name = Employee.getName();

        System.out.println("Decorator Caller Thread: " + Thread.currentThread().getName());

        System.out.println("Captured Name: " + name);

        return () -> {

            try {

                Employee.setName(name);

                System.out.println("Decorator Worker Thread: " + Thread.currentThread().getName());

//                runnable.run();

            } finally {
                Employee.clear();
            }
        };
    }
}
