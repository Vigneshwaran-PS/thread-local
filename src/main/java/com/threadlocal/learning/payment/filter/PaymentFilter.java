package com.threadlocal.learning.payment.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Order(2)
@Component
public class PaymentFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        try {
            String empTraceId = request.getHeader("X-Pay-Id");

            if (empTraceId != null) {
                MDC.put("payId", empTraceId);
            }

        } catch (Exception e) {
            logger.warn("Failed to populate employee MDC", e);
        }

        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.remove("payId");
        }
    }
}
