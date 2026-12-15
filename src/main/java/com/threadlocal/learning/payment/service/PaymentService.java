package com.threadlocal.learning.payment.service;

import com.threadlocal.learning.order.exception.OrderException;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.concurrent.Semaphore;

@Service
@Slf4j
public class PaymentService {

    private volatile Semaphore semaphore = new Semaphore(2);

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
}
