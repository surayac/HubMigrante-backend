package com.project.HubMigrante.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.HubMigrante.dto.request.SimulationRequestDTO;
import com.project.HubMigrante.dto.response.SimulationResponseDTO;
import com.project.HubMigrante.exception.ForbiddenException;
import com.project.HubMigrante.exception.NotFoundException;
import com.project.HubMigrante.service.simulation.SimulationService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SimulationController.class)
@AutoConfigureMockMvc(addFilters = false)
class SimulationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SimulationService simulationService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateSimulation() throws Exception {

        SimulationRequestDTO req = new SimulationRequestDTO();
        req.setOverEighteen(true);
        req.setHasJobOffer(false);
        req.setWorksRemotely(true);
        req.setEnrollmentConfirmed(true);
        req.setMontlyIncome("5500");

        SimulationResponseDTO resp = SimulationResponseDTO.builder()
                .simulationId(100L)
                .visaId(2L)
                .visaType("Work Visa")
                .message("Simulation created successfully")
                .createdAt(LocalDate.now())
                .build();

        when(simulationService.createSimulation(any(SimulationRequestDTO.class)))
                .thenReturn(resp);

        mockMvc.perform(
                post("/api/v1/simulations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.simulationId").value(100))
                .andExpect(jsonPath("$.visaId").value(2))
                .andExpect(jsonPath("$.visaType").value("Work Visa"))
                .andExpect(jsonPath("$.message").value("Simulation created successfully"));
    }

    @Test
    void testGetMySimulations() throws Exception {

        SimulationResponseDTO s1 = SimulationResponseDTO.builder()
                .simulationId(1L)
                .visaId(10L)
                .visaType("Study Visa")
                .message("OK")
                .createdAt(LocalDate.now())
                .build();

        SimulationResponseDTO s2 = SimulationResponseDTO.builder()
                .simulationId(2L)
                .visaId(20L)
                .visaType("Tourist Visa")
                .message("Approved")
                .createdAt(LocalDate.now())
                .build();

        List<SimulationResponseDTO> list = Arrays.asList(s1, s2);

        when(simulationService.getSimulationsForLoggedUser()).thenReturn(list);

        mockMvc.perform(get("/api/v1/simulations/me"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].simulationId").value(1))
                .andExpect(jsonPath("$[1].simulationId").value(2));
    }

    @Test
    void testDeleteSimulation() throws Exception {

        doNothing().when(simulationService).deleteSimulationById(10L);

        mockMvc.perform(delete("/api/v1/simulations/10"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testDeleteSimulation_NotFound() throws Exception {

        doThrow(new NotFoundException("Simulation not found"))
                .when(simulationService).deleteSimulationById(10L);

        mockMvc.perform(delete("/api/v1/simulations/10"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Simulation not found"));
    }

    @Test
    void testDeleteSimulation_Forbidden() throws Exception {

        doThrow(new ForbiddenException("You cannot delete this simulation."))
                .when(simulationService).deleteSimulationById(10L);

        mockMvc.perform(delete("/api/v1/simulations/10"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.message").value("You cannot delete this simulation."));
    }
}
