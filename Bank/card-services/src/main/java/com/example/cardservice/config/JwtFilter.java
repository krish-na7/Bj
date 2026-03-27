package com.example.cardservice.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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

        /* Check Header */

        if(header == null ||
                !header.startsWith("Bearer ")){

            ((HttpServletResponse) response)
                    .sendError(401,
                            "Missing Token");

            return;

        }

        /* Save header for later */

        req.setAttribute(
                "Authorization",
                header
        );

        String token =
                header.substring(7);

        /* Validate */

        if(!jwtUtil.validateToken(token)){

            ((HttpServletResponse) response)
                    .sendError(401,
                            "Invalid Token");

            return;

        }

        chain.doFilter(request,response);

    }
}