package com.threadlocal.learning.filter;

import com.threadlocal.learning.dto.Employee;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


@Component
public class EmployeeFilter extends OncePerRequestFilter {


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {

            String name = request.getHeader("emp-name");
            Employee.setName(name);

            System.out.println("Filter Thread: "
                    + Thread.currentThread().getName());

            System.out.println("Filter Name: "
                    + Employee.getName());

            filterChain.doFilter(request,response);
        }finally {
            Employee.clear();
        }

    }
}
