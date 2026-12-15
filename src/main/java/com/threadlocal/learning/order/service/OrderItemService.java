package com.threadlocal.learning.order.service;

import com.threadlocal.learning.order.dto.OrderRequestDTO;
import com.threadlocal.learning.order.repo.OrderItemRepo;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class OrderItemService {

    private final OrderItemRepo orderItemRepo;

    public OrderItemService(OrderItemRepo orderItemRepo) {
        this.orderItemRepo = orderItemRepo;
    }

    @Async
    public void saveOrderItems(OrderRequestDTO order) {

        if(order != null && order.getOrderItems() != null && !order.getOrderItems().isEmpty()){
            orderItemRepo.saveAll(order.getOrderItems());
        }else{
            System.out.println("Order Items is missing");
        }
    }
}
