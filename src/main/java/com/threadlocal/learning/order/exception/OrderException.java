package com.threadlocal.learning.order.exception;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.server.ResponseStatusException;

public class OrderException extends ResponseStatusException {

    public OrderException(HttpStatusCode status) {
        super(status);
    }

    public OrderException(HttpStatusCode status, @Nullable String reason) {
        super(status, reason);
    }
}
