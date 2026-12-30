package com.project.HubMigrante.mapper;

import com.project.HubMigrante.dto.response.SimulationResponseDTO;
import com.project.HubMigrante.entity.Simulation;
import com.project.HubMigrante.entity.User;
import com.project.HubMigrante.entity.Visa;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import static org.junit.jupiter.api.Assertions.*;

class SimulationMapperTest {

    private final SimulationMapper mapper = Mappers.getMapper(SimulationMapper.class);

    @Test
    void shouldMapSimulationToDTO() {
        User user = User.builder()
                .id(10L)
                .name("John Doe")
                .email("john@test.com")
                .build();

        Visa visa = new Visa();
        visa.setId(5L);
        visa.setType("Work");

        Simulation simulation = Simulation.builder()
                .id(1L)
                .overEighteen(true)
                .hasJobOffer(true)
                .worksRemotely(false)
                .enrollmentConfirmed(false)
                .montlyIncome("3000")
                .user(user)
                .visa(visa)
                .build();

        SimulationResponseDTO dto = mapper.toDTO(simulation);

        assertEquals(1L, dto.getSimulationId());
        assertEquals(5L, dto.getVisaId());
        assertEquals("Work", dto.getVisaType());

        assertNull(dto.getMessage());
    }
}
