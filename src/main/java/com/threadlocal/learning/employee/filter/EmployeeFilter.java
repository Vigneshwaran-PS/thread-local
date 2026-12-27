package com.threadlocal.learning.employee.filter;

import com.threadlocal.learning.employee.dto.Employee;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


@Component
@Order(1)
public class EmployeeFilter extends OncePerRequestFilter {


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String requestId = request.getHeader("X-Request-ID");
        try {
            String name = request.getHeader("emp-name");

            Map<String,String> map = new HashMap<>();
            map.put("requestId",requestId);
            MDC.setContextMap(map);

            Employee.setName(name);

            System.out.println("Filter Thread: "
                    + Thread.currentThread().getName());

            System.out.println("Filter Name: "
                    + Employee.getName());

            System.out.println("Filter Name: "
                    + MDC.get("requestId"));

            filterChain.doFilter(request,response);
        }finally {
            Employee.clear();
            if (requestId == null) {
                MDC.remove("requestId");
            } else {
                MDC.put("requestId", requestId);
            }
        }

    }
}
