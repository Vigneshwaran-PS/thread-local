package com.threadlocal.learning.order.service;

import com.threadlocal.learning.order.exception.OrderException;
import jakarta.transaction.Transactional;
import com.threadlocal.learning.order.dto.OrderRequestDTO;
import com.threadlocal.learning.order.repo.OrderRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderService {

    private final OrderRepo orderRepo;
    public final OrderItemService orderItemService;

    public OrderService(OrderRepo orderRepo, OrderItemService orderItemService) {
        this.orderRepo = orderRepo;
        this.orderItemService = orderItemService;
    }

    @Transactional(rollbackOn = OrderException.class)
    public String createOrder(OrderRequestDTO order){
        try {
            saveOrder(order);
            orderItemService.saveOrderItems(order);
            Thread.sleep(10000);
//            throw new OrderException(HttpStatus.INTERNAL_SERVER_ERROR,"Failed to create order");
            return "success";
        }catch (OrderException e){
            log.info("OrderException occurred : {}",e.getMessage(),e);
            throw new OrderException(HttpStatus.valueOf(e.getStatusCode().value()),e.getReason());
        } catch (Exception e){
            log.info("Exception occurred : {}",e.getMessage(),e);
            throw new OrderException(HttpStatus.INTERNAL_SERVER_ERROR,"Something went wrong.");
        }
    }

    private void saveOrder(OrderRequestDTO order) {
        orderRepo.save(order.getOrder());
    }

}
