package com.project.HubMigrante.mapper;

import com.project.HubMigrante.dto.response.SimulationResponseDTO;
import com.project.HubMigrante.entity.Simulation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SimulationMapper {

    @Mapping(source = "id", target = "simulationId")
    @Mapping(source = "visa.id", target = "visaId")
    @Mapping(source = "visa.type", target = "visaType")
    @Mapping(target = "message", ignore = true) 
    SimulationResponseDTO toDTO(Simulation simulation);
}