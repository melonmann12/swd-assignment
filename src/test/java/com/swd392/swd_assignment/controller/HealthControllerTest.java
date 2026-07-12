package com.swd392.swd_assignment.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Slice test for {@link HealthController}.
 * Uses {@code @WebMvcTest} so no Spring Data, database, or Supabase connection
 * is required. This test must pass without any local .env configuration.
 */
@WebMvcTest(HealthController.class)
class HealthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAppHealth_shouldReturn200WithStatusUp() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.application").value("swd_assignment"));
    }

    @Test
    void getProjectInfo_shouldReturn200WithProjectName() throws Exception {
        mockMvc.perform(get("/api/public/project-info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Baking Ingredients Online Shopping System"))
                .andExpect(jsonPath("$.course").value("SWD392"));
    }
}
