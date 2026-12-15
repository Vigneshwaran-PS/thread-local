package com.threadlocal.learning.order.exception;

import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(OrderException.class)
    public ProblemDetail handleOrderException(OrderException exception){
        return ProblemDetail.forStatusAndDetail(
                exception.getStatusCode(),
                exception.getReason()
        );
    }
}
