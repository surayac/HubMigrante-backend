package com.project.HubMigrante.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SimulationRequestDTO {

    @NotNull(message = "Field overEighteen is mandatory.")
    private Boolean overEighteen;

    @NotNull(message = "Field hasJobOffer is mandatory.")
    private Boolean hasJobOffer;

    @NotNull(message = "Field worksRemotely is mandatory.")
    private Boolean worksRemotely;

    @NotNull(message = "Field enrollmentConfirmed is mandatory.")
    private Boolean enrollmentConfirmed;

    @NotBlank(message = "Field montlyIncome is mandatory.")
    private String montlyIncome;
}
