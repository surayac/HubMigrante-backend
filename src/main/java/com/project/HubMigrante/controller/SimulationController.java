package com.project.HubMigrante.controller;

import org.springframework.web.bind.annotation.RestController;

import com.project.HubMigrante.dto.request.SimulationRequestDTO;
import com.project.HubMigrante.dto.response.SimulationResponseDTO;
import com.project.HubMigrante.service.simulation.SimulationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/v1/simulations")
@RequiredArgsConstructor

public class SimulationController {
   private final SimulationService simulationService;

    @PostMapping
    public SimulationResponseDTO createSimulation(@Valid @RequestBody SimulationRequestDTO dto) {
        return simulationService.createSimulation(dto);
    } 
}
