package com.threadlocal.learning.payment.service;

import com.threadlocal.learning.order.exception.OrderException;
import com.threadlocal.learning.payment.executors.PaymentExecutor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Semaphore;

import static com.threadlocal.learning.payment.executors.PaymentExecutor.submitTaskAsync;

@Service
@Slf4j
public class PaymentService {

    private final Semaphore semaphore = new Semaphore(2);
    private final ThreadPoolTaskExecutor threadPoolTaskExecutor;
    private final PaymentAsyncService paymentAsyncService;

    public PaymentService(@Qualifier("paymentExecutorV3") ThreadPoolTaskExecutor threadPoolTaskExecutor, PaymentAsyncService paymentAsyncService) {
        this.threadPoolTaskExecutor = threadPoolTaskExecutor;
        this.paymentAsyncService = paymentAsyncService;
    }

    @SneakyThrows
    public void processPayment() {
      log.info("Thread name :::::: {}  is virtual thread ::: {}",Thread.currentThread().getName(),Thread.currentThread().isVirtual());

        boolean accquired = semaphore.tryAcquire();

        try {
            if (accquired){
                Thread.sleep(10000);
                log.info("Thread name :::::: {} ",Thread.currentThread().getName() + " Payment went through");
            }else{
                throw new OrderException(HttpStatus.INTERNAL_SERVER_ERROR,"Something went wrong");
            }
        }finally {
            if(accquired){
                semaphore.release();
            }
        }

    }

    public String capturePayment() {
        try {
            log.info("Employee Service thread name - {} ",Thread.currentThread().getName());
            CompletableFuture<String> completableFuture = submitTask(test());
            String result = completableFuture.join();
            System.out.println("Result : "+result);
            paymentAsyncService.sendSuccessSms();
            return result;

        }catch (OrderException e){
            log.info("OrderException occurred while capturing payment - {} ",e.getMessage(),e);
            throw new OrderException(e.getStatusCode(),e.getReason());
        }catch (Exception e){
            log.info("Exception occurred while capturing payment - {} ",e.getMessage(),e);
            throw new OrderException(HttpStatus.INTERNAL_SERVER_ERROR,"Something went wrong.");
        }
    }

    public Callable<String> test(){
        return () -> {
            Thread.sleep(5000);
            log.info("Employee task thread name - {} ",Thread.currentThread().getName());
            return "Success";
        };
    }


    private CompletableFuture<String> submitTask(Callable<String> callable){
        log.info("Employee submitTask thread name - {} ",Thread.currentThread().getName());
        CompletableFuture<String> completableFuture = new CompletableFuture<>();
        try {
            log.info("Employee completableFuture thread name - {} ",Thread.currentThread().getName());
            threadPoolTaskExecutor.execute(() -> {
                log.info("Employee executor thread name - {} ",Thread.currentThread().getName());
                try {
                    completableFuture.complete(callable.call());
                } catch (Throwable e) {
                    completableFuture.completeExceptionally(e);
                }
            });
        }catch (Exception e){
            completableFuture.completeExceptionally(e);
        }
        return completableFuture;
    }
}
