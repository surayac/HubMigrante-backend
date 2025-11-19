package com.project.HubMigrante.service;

import com.project.HubMigrante.dto.request.SimulationRequestDTO;
import com.project.HubMigrante.dto.response.SimulationResponseDTO;
import com.project.HubMigrante.entity.Simulation;
import com.project.HubMigrante.entity.User;
import com.project.HubMigrante.entity.Visa;
import com.project.HubMigrante.mapper.SimulationMapper;
import com.project.HubMigrante.repository.SimulationRepository;
import com.project.HubMigrante.repository.UserRepository;
import com.project.HubMigrante.repository.VisaRepository;
import com.project.HubMigrante.service.simulation.SimulationServiceImpl;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SimulationServiceImplTest {

    @Mock private SimulationRepository simulationRepository;
    @Mock private UserRepository userRepository;
    @Mock private VisaRepository visaRepository;
    @Mock private SimulationMapper simulationMapper;

    @Mock private Authentication authentication;
    @Mock private SecurityContext securityContext;

    @InjectMocks
    private SimulationServiceImpl simulationService;

    private User mockUser;

    @BeforeEach
    void setup() {
        mockUser = new User();
        mockUser.setId(1L);
        mockUser.setEmail("user@test.com");

        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn("user@test.com");
        SecurityContextHolder.setContext(securityContext);

        when(userRepository.findByEmail("user@test.com"))
                .thenReturn(Optional.of(mockUser));
    }

    // --------------------------------------------------------------------
    // TEST createSimulation()
    // --------------------------------------------------------------------
    @Test
    void testCreateSimulation_StudyVisa() {

        SimulationRequestDTO dto = new SimulationRequestDTO();
        dto.setOverEighteen(false); // triggers "Study"
        dto.setHasJobOffer(false);
        dto.setWorksRemotely(false);
        dto.setEnrollmentConfirmed(true);
        dto.setMontlyIncome("800");

        Visa visa = new Visa();
        visa.setId(5L);
        visa.setType("Study");

        when(visaRepository.findByType("Study")).thenReturn(Optional.of(visa));

        Simulation saved = Simulation.builder()
                .id(100L)
                .visa(visa)
                .user(mockUser)
                .createdAt(LocalDate.now())
                .build();

        when(simulationRepository.save(any(Simulation.class))).thenReturn(saved);

        SimulationResponseDTO mapped = SimulationResponseDTO.builder()
                .simulationId(100L)
                .visaId(5L)
                .visaType("Study")
                .createdAt(LocalDate.now())
                .build();

        when(simulationMapper.toDTO(saved)).thenReturn(mapped);

        SimulationResponseDTO response = simulationService.createSimulation(dto);

        assertEquals("Study", response.getVisaType());
        assertEquals("Based on your answers, the Study visa is the most suitable.", response.getMessage());

        verify(simulationRepository).save(any(Simulation.class));
    }

    // --------------------------------------------------------------------
    // TEST createSimulation() -> Digital Nomad Visa
    // --------------------------------------------------------------------
    @Test
    void testCreateSimulation_DigitalNomadVisa() {

        SimulationRequestDTO dto = new SimulationRequestDTO();
        dto.setOverEighteen(true);
        dto.setHasJobOffer(false);
        dto.setWorksRemotely(true);
        dto.setEnrollmentConfirmed(true);
        dto.setMontlyIncome("3000"); // meets income

        Visa visa = new Visa();
        visa.setType("DigitalNomad");

        when(visaRepository.findByType("DigitalNomad"))
                .thenReturn(Optional.of(visa));

        Simulation saved = Simulation.builder()
                .id(200L)
                .visa(visa)
                .user(mockUser)
                .build();

        when(simulationRepository.save(any(Simulation.class))).thenReturn(saved);

        SimulationResponseDTO dtoMapped = SimulationResponseDTO.builder()
                .simulationId(200L)
                .visaType("DigitalNomad")
                .createdAt(LocalDate.now())
                .build();

        when(simulationMapper.toDTO(saved)).thenReturn(dtoMapped);

        SimulationResponseDTO result = simulationService.createSimulation(dto);

        assertEquals("DigitalNomad", result.getVisaType());
        assertEquals(
                "Your remote work and income meet the requirements for the Digital Nomad visa.",
                result.getMessage()
        );
    }

    // --------------------------------------------------------------------
    // TEST getSimulationsForLoggedUser()
    // --------------------------------------------------------------------
    @Test
    void testGetSimulationsForLoggedUser() {

        Visa visa = new Visa();
        visa.setType("Work");

        Simulation sim = Simulation.builder()
                .id(10L)
                .visa(visa)
                .user(mockUser)
                .createdAt(LocalDate.now())
                .build();

        List<Simulation> simulations = List.of(sim);

        when(simulationRepository.findByUserId(1L)).thenReturn(simulations);

        SimulationResponseDTO mapped = SimulationResponseDTO.builder()
                .simulationId(10L)
                .visaType("Work")
                .build();

        when(simulationMapper.toDTO(sim)).thenReturn(mapped);

        List<SimulationResponseDTO> result = simulationService.getSimulationsForLoggedUser();

        assertEquals(1, result.size());
        assertEquals("Work", result.get(0).getVisaType());
        assertEquals(
                "Since you have a job offer, we recommend the Work visa.",
                result.get(0).getMessage()
        );
    }

    // --------------------------------------------------------------------
    // TEST deleteSimulationById() --> success
    // --------------------------------------------------------------------
    @Test
    void testDeleteSimulationById_Success() {

        Simulation sim = new Simulation();
        sim.setId(33L);
        sim.setUser(mockUser);

        when(simulationRepository.findById(33L)).thenReturn(Optional.of(sim));

        assertDoesNotThrow(() -> simulationService.deleteSimulationById(33L));

        verify(simulationRepository).delete(sim);
    }

    // --------------------------------------------------------------------
    // TEST deleteSimulationById() -> Forbidden
    // --------------------------------------------------------------------
    @Test
    void testDeleteSimulationById_Forbidden() {

        User anotherUser = new User();
        anotherUser.setId(999L);

        Simulation sim = new Simulation();
        sim.setId(33L);
        sim.setUser(anotherUser);

        when(simulationRepository.findById(33L)).thenReturn(Optional.of(sim));

        RuntimeException ex =
                assertThrows(RuntimeException.class, () -> simulationService.deleteSimulationById(33L));

        assertEquals("You cannot delete this simulation.", ex.getMessage());
    }

    // --------------------------------------------------------------------
    // TEST deleteSimulationById() -> Not Found
    // --------------------------------------------------------------------
    @Test
    void testDeleteSimulationById_NotFound() {

        when(simulationRepository.findById(33L)).thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(RuntimeException.class, () -> simulationService.deleteSimulationById(33L));

        assertEquals("Simulation not found", ex.getMessage());
    }
}
