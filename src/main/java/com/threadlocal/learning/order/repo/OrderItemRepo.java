package com.threadlocal.learning.order.repo;

import com.threadlocal.learning.order.entity.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepo extends JpaRepository<OrderItems,String> {
}
