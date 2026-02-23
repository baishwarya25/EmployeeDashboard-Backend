package com.helloworld.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class GrafanaInterceptor implements HandlerInterceptor {

    @Value("${grafana.api.token}")
    private String secretToken;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        
        // 1. Check where the request is coming from (Origin)
        String origin = request.getHeader("Origin");
        
        // 2. Get the Authorization Header (for Grafana)
        String authHeader = request.getHeader("Authorization");

        // OPTION A: If it's your React Frontend, let it through immediately
        if ("http://localhost:3001".equals(origin)) {
            return true;
        }

        // OPTION B: If it's Grafana, check for the secret token
        if (authHeader != null && authHeader.equals("Bearer " + secretToken)) {
            return true;
        }

        // OPTION C: If it's a browser test (no origin) and matches token, let it through
        if (authHeader != null && authHeader.equals("Bearer " + secretToken)) {
            return true;
        }

        // If neither, block the request
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return false;
    }
}