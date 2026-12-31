package com.project.HubMigrante.security;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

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
class SecurityRulesTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtService jwtService;

    @MockBean
    private SimulationService simulationService;

    @MockBean
    private CustomAuthenticationManager customAuthenticationManager;

    @Test
    void requestWithoutTokenGets401() throws Exception {
        mockMvc.perform(get("/api/v1/simulations/me"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void requestWithInvalidTokenGets401() throws Exception {
        mockMvc.perform(get("/api/v1/simulations/me").header("Authorization", "Bearer not-a-token"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void requestWithValidTokenGetsThrough() throws Exception {
        String token = jwtService.createToken("ana@example.com", List.of("USER"));

        mockMvc.perform(get("/api/v1/simulations/me").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }
}
