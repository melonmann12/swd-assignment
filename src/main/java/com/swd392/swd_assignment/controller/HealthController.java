package com.swd392.swd_assignment.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * General application health and public project information endpoints.
 */
@RestController
@RequestMapping("/api")
public class HealthController {

    /**
     * GET /api/health
     * Confirms the Spring Boot application is running.
     */
    @GetMapping("/health")
    public Map<String, String> appHealth() {
        return Map.of(
                "status",      "UP",
                "application", "swd_assignment"
        );
    }

    /**
     * GET /api/public/project-info
     * Returns non-sensitive project metadata for frontend integration verification.
     */
    @GetMapping("/public/project-info")
    public Map<String, String> projectInfo() {
        return Map.of(
                "name",     "Baking Ingredients Online Shopping System",
                "course",   "SWD392",
                "backend",  "Spring Boot 3 / Java 17",
                "database", "Supabase PostgreSQL"
        );
    }
}
