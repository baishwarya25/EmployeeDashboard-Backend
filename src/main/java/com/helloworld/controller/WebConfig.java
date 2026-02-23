package com.helloworld.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private GrafanaInterceptor grafanaInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // This protects your employee API
        registry.addInterceptor(grafanaInterceptor).addPathPatterns("/api/employees");
    }
}