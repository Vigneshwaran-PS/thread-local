package com.threadlocal.learning.employee.config;

import com.threadlocal.learning.employee.decorator.TaskDecoratorImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
@EnableAsync
public class EmployeeAsyncCOnfig {


    @Bean("employeeExecutor")
    public ThreadPoolTaskExecutor executor(){

        ThreadPoolTaskExecutor executor =
                new ThreadPoolTaskExecutor();

        executor.setCorePoolSize(1);
        executor.setMaxPoolSize(1);
        executor.setQueueCapacity(10);
        executor.setThreadNamePrefix("employee-");

        executor.setTaskDecorator(new TaskDecoratorImpl());

        return executor;
    }
}
