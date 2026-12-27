package com.threadlocal.learning.payment.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentAsyncService {


    @Async("paymentExecutorV3")
    public void sendSuccessSms(){
        log.info("SMS send Thread name {} ", Thread.currentThread().getName());
    }

}
