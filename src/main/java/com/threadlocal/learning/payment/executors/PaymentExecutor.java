package com.threadlocal.learning.payment.executors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
public final class PaymentExecutor {

    public static final int CORE_POOL_SIZE = 1;
    public static final int MAX_POOL_SIZE = 1;
    public static final int MAX_QUEUE_LENGTH = 4;
    private static final int IDLE_SHUTDOWN_TIMEOUT = 5;

    private static final ThreadFactory threadFactory =
            Thread.ofVirtual().name("payment_executor_virtual_thread_", 1).factory();
    // Daemon thread so the scheduler never keeps the JVM alive
    private static final ScheduledExecutorService scheduledExecutorService =
            Executors.newSingleThreadScheduledExecutor(Thread.ofPlatform().daemon().factory());
    private static final AtomicInteger activeTask = new AtomicInteger(0);

    // Guarded by PaymentExecutor.class (all synchronized static methods below)
    private static ThreadPoolTaskExecutor threadPoolTaskExecutor;

    private PaymentExecutor() {
    }

    private static synchronized ThreadPoolTaskExecutor getExecutor() {
        if (threadPoolTaskExecutor == null) {
            log.info("Executor initialized :::: ");
            ThreadPoolTaskExecutor t = new ThreadPoolTaskExecutor();
            t.setCorePoolSize(CORE_POOL_SIZE);
            t.setMaxPoolSize(MAX_POOL_SIZE);
            t.setQueueCapacity(MAX_QUEUE_LENGTH);
            t.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());
            t.setKeepAliveSeconds(0);
            t.setThreadFactory(threadFactory);
            t.initialize();
            threadPoolTaskExecutor = t;
        }
        return threadPoolTaskExecutor;
    }

    // Count and get under the same lock as shutdownIfIdle, so the pool can't be shut down in between
    private static synchronized ThreadPoolTaskExecutor acquireExecutor() {
        activeTask.incrementAndGet();
        return getExecutor();
    }

    private static void release() {
        if (activeTask.decrementAndGet() == 0) {
            scheduledExecutorService.schedule(PaymentExecutor::shutdownIfIdle, IDLE_SHUTDOWN_TIMEOUT, TimeUnit.SECONDS);
        }
    }

    // Runs IDLE_SHUTDOWN_TIMEOUT seconds after the last task; skips if new tasks arrived meanwhile
    private static synchronized void shutdownIfIdle() {
        log.info("Active count : {} ", activeTask.get());
        if (activeTask.get() == 0 && threadPoolTaskExecutor != null) {
            threadPoolTaskExecutor.shutdown();
            threadPoolTaskExecutor = null;
            log.info("Executor shut down after idle :::: ");
        }
    }

    public static <T> CompletableFuture<T> submitTaskAsync(Callable<T> callable) {
        CompletableFuture<T> completableFuture = new CompletableFuture<>();
        try {
            acquireExecutor().submit(() -> {
                try {
                    completableFuture.complete(callable.call());
                } catch (Throwable e) {
                    completableFuture.completeExceptionally(e);
                } finally {
                    release();
                }
            });
        } catch (RuntimeException e) {
            // Rejected (queue full): undo the count and fail the caller instead of leaving it waiting
            log.warn("Payment task rejected - active: {}, message: {}", activeTask.get(), e.getMessage());
            release();
            completableFuture.completeExceptionally(e);
        }
        return completableFuture;
    }
}