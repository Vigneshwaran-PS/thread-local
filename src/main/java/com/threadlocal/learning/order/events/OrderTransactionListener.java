package com.threadlocal.learning.order.events;

import com.threadlocal.learning.order.dto.OrderRequestDTO;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class OrderTransactionListener {

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(OrderRequestDTO event) {
        System.out.println("BEFORE_COMMIT order=" + event.getOrder().getId());
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void afterCommit(OrderRequestDTO event) {
        System.out.println("AFTER_COMMIT order=" + event.getOrder().getId());
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_ROLLBACK)
    public void afterRollback(OrderRequestDTO event) {
        System.out.println("AFTER_ROLLBACK order=" + event.getOrder().getId());
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMPLETION)
    public void afterCompletion(OrderRequestDTO event) {
        System.out.println("AFTER_COMPLETION order=" + event.getOrder().getId());
    }
}