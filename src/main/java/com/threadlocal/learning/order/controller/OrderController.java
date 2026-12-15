package com.threadlocal.learning.order.controller;

import com.threadlocal.learning.order.dto.OrderRequestDTO;
import com.threadlocal.learning.order.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/order")
@RestController
public class OrderController {


    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create")
    public String createOrder(@RequestBody OrderRequestDTO orderRequestDTO){
        orderService.createOrderV2(orderRequestDTO);
        return "Success";
    }
}
