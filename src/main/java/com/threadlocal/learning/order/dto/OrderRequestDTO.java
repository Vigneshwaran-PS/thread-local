package com.threadlocal.learning.order.dto;

import lombok.Data;
import com.threadlocal.learning.order.entity.OrderEntity;
import com.threadlocal.learning.order.entity.OrderItems;

import java.util.List;

@Data
public class OrderRequestDTO {

    private OrderEntity order;
    private List<OrderItems> orderItems;

}
