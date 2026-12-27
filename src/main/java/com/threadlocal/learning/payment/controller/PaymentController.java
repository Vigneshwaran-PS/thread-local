package com.threadlocal.learning.payment.controller;

import com.threadlocal.learning.payment.service.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    @PostMapping("/save")
    public String processPayment(){
        paymentService.processPayment();
        return "success";
    }


    @PostMapping("/capture")
    public String capturePayment(){
        log.info("Employee Controller thread name - {} ",Thread.currentThread().getName());
        return paymentService.capturePayment();

    }
}
