package com.example.accountservice.config;

/* Spring Imports */

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/* Jakarta Servlet Imports */

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/* Java Imports */

import java.io.IOException;

@Component
public class JwtFilter implements Filter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public void doFilter(

            ServletRequest request,

            ServletResponse response,

            FilterChain chain)

            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        String header =
                req.getHeader("Authorization");

        /* Check header */

        if(header == null ||
                !header.startsWith("Bearer ")){

            ((HttpServletResponse) response)
                    .sendError(401,
                            "Missing Token");

            return;

        }

        String token =
                header.substring(7);

        /* Validate token */

        if(!jwtUtil.validateToken(token)){

            ((HttpServletResponse) response)
                    .sendError(401,
                            "Invalid Token");

            return;

        }

        /* Continue request */

        chain.doFilter(request,response);

    }
}