package com.swd392.swd_assignment.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Centralized CORS configuration for the REST API.
 *
 * <p>Allows the React development server ({@code http://localhost:5173} by default)
 * to call the backend. Override the allowed origin via the {@code CORS_ALLOWED_ORIGINS}
 * environment variable when deploying to staging or production.
 *
 * <p>Example {@code .env} override:
 * <pre>
 *   CORS_ALLOWED_ORIGINS=https://staging.myapp.com
 * </pre>
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.cors.allowed-origins:http://localhost:5173}")
    private String allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins.split(","))
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
