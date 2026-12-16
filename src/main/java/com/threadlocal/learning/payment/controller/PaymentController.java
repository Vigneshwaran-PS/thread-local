package com.threadlocal.learning.payment.controller;

import com.threadlocal.learning.payment.service.PaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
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
        return paymentService.capturePayment();

    }
}
