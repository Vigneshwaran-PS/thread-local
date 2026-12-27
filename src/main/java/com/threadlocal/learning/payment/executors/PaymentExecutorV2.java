package com.threadlocal.learning.payment.executors;

import com.threadlocal.learning.payment.decorator.PaymentDecorator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

@Configuration
public class PaymentExecutorV2 {


    public static final int CORE_POOL_SIZE = 1;
    public static final int MAX_POOL_SIZE = 1;
    public static final int MAX_QUEUE_LENGTH = 4;
    private static final int IDLE_SHUTDOWN_TIMEOUT = 5;
    private static final int KEEP_ALIVE_TIME = 5;

    private static final ThreadFactory threadFactory =
            Thread.ofVirtual().name("payment_executor_virtual_thread_", 1).factory();
    private static final ScheduledExecutorService scheduledExecutorService =
            Executors.newSingleThreadScheduledExecutor(Thread.ofPlatform().daemon().factory());

    public PaymentExecutorV2() {
    }


    @Bean(name = "paymentExecutorV3")
    public ThreadPoolTaskExecutor threadPoolTaskExecutor(){
        ThreadPoolTaskExecutor t = new ThreadPoolTaskExecutor();
        t.setCorePoolSize(CORE_POOL_SIZE);
        t.setMaxPoolSize(MAX_POOL_SIZE);
        t.setQueueCapacity(MAX_QUEUE_LENGTH);
        t.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());
        t.setKeepAliveSeconds(KEEP_ALIVE_TIME);
        t.setThreadFactory(threadFactory);
        t.setTaskDecorator(new PaymentDecorator());
        t.initialize();
        return t;
    }
}
