package com.project.HubMigrante.dto.response;

import java.time.LocalDate;

import lombok.*;

@Data
@Builder
public class SimulationResponseDTO {

    private Long simulationId;
    private Long visaId;
    private String visaType;
    private String message; 
    private LocalDate createdAt;
}
