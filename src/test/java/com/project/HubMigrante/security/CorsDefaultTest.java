package com.project.HubMigrante.security;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import com.project.HubMigrante.controller.SimulationController;
import com.project.HubMigrante.service.simulation.SimulationService;

@WebMvcTest(SimulationController.class)
@Import({ SpringConfig.class, JwtService.class })
@TestPropertySource(properties = "jwt.secret=test-secret-test-secret-test-secret-test-secret-test-secret-1234")
class CorsDefaultTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SimulationService simulationService;

    @MockBean
    private CustomAuthenticationManager customAuthenticationManager;

    @Test
    void allowsTheLocalFrontendWhenNothingIsConfigured() throws Exception {
        mockMvc.perform(options("/api/v1/simulations/me")
                .header("Origin", "http://localhost:5173")
                .header("Access-Control-Request-Method", "GET"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5173"));
    }
}
