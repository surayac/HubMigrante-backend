package com.project.HubMigrante.service.simulation;

import java.util.List;

import com.project.HubMigrante.dto.request.SimulationRequestDTO;
import com.project.HubMigrante.dto.response.SimulationResponseDTO;

public interface SimulationService {

    SimulationResponseDTO createSimulation(SimulationRequestDTO dto);
    List<SimulationResponseDTO> getSimulationsForLoggedUser();
    void deleteSimulationById(Long id);
}