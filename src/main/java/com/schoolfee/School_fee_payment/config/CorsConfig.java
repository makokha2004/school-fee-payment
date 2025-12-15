package com.schoolfee.School_fee_payment.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Allow requests from your React development server's origin (IP and Localhost)
        registry.addMapping("/api/**") // Apply this CORS policy to all API paths
                .allowedOrigins(
                        "http://localhost:3001",
                        "http://127.0.0.1:3001",
                        "http://192.168.1.100:3001", // Your specific network IP
                        "http://localhost:3002",
                        "http://127.0.0.1:3002"
                )
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Allow necessary HTTP methods
                .allowedHeaders("*") // Allow all headers
                .allowCredentials(true); // Allow sending cookies/auth headers if needed
    }
}