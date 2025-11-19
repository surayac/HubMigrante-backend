package com.project.HubMigrante.controller;

import org.springframework.web.bind.annotation.RestController;

import com.project.HubMigrante.dto.request.SimulationRequestDTO;
import com.project.HubMigrante.dto.response.SimulationResponseDTO;
import com.project.HubMigrante.service.simulation.SimulationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    @GetMapping("/me")
    public List<SimulationResponseDTO> getMySimulations() {
        return simulationService.getSimulationsForLoggedUser();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSimulation(@PathVariable Long id) {
        simulationService.deleteSimulationById(id);
        return ResponseEntity.noContent().build();
    }
}
