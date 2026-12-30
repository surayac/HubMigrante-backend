package com.project.HubMigrante.service.simulation;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.project.HubMigrante.dto.request.SimulationRequestDTO;
import com.project.HubMigrante.dto.response.SimulationResponseDTO;
import com.project.HubMigrante.entity.Simulation;
import com.project.HubMigrante.entity.User;
import com.project.HubMigrante.entity.Visa;
import com.project.HubMigrante.exception.ForbiddenException;
import com.project.HubMigrante.exception.NotFoundException;
import com.project.HubMigrante.exception.UnauthorizedException;
import com.project.HubMigrante.mapper.SimulationMapper;
import com.project.HubMigrante.repository.SimulationRepository;
import com.project.HubMigrante.repository.UserRepository;
import com.project.HubMigrante.repository.VisaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SimulationServiceImpl implements SimulationService {
    private final SimulationRepository simulationRepository;
    private final UserRepository userRepository;
    private final VisaRepository visaRepository;
    private final SimulationMapper simulationMapper;

    @Override
    public SimulationResponseDTO createSimulation(SimulationRequestDTO dto) {

        User user = getLoggedUser();
        Visa visa = determineVisa(dto);
        String message = determineMessage(visa.getType());

        Simulation simulation = Simulation.builder()
                .overEighteen(dto.getOverEighteen())
                .hasJobOffer(dto.getHasJobOffer())
                .worksRemotely(dto.getWorksRemotely())
                .enrollmentConfirmed(dto.getEnrollmentConfirmed())
                .montlyIncome(dto.getMontlyIncome())
                .user(user)
                .visa(visa)
                .build();

        Simulation saved = simulationRepository.save(simulation);

        SimulationResponseDTO response = simulationMapper.toDTO(saved);

        response.setMessage(message);

        return response;
    }

    private User getLoggedUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UnauthorizedException("Your session is no longer valid. Please log in again."));
    }

    private Visa determineVisa(SimulationRequestDTO dto) {

        if (!dto.getOverEighteen()) {
            return findVisa("Study");
        }

        if (dto.getHasJobOffer()) {
            return findVisa("Work");
        }

        if (dto.getWorksRemotely() && incomeAbove(dto.getMontlyIncome(), 2500)) {
            return findVisa("DigitalNomad");
        }

        if (!dto.getHasJobOffer() && incomeAbove(dto.getMontlyIncome(), 2800)) {
            return findVisa("NonLucrative");
        }

        return findVisa("Study");
    }

    private Visa findVisa(String type) {
        return visaRepository.findByType(type)
                .orElseThrow(() -> new RuntimeException("Visa '" + type + "' not found."));
    }

    private boolean incomeAbove(String incomeStr, int min) {
        try {
            int income = Integer.parseInt(incomeStr.replaceAll("[^0-9]", ""));
            return income >= min;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private String determineMessage(String visaType) {
        return switch (visaType) {
            case "Study" ->
                "Based on your answers, the Study visa is the most suitable.";
            case "Work" ->
                "Since you have a job offer, we recommend the Work visa.";
            case "DigitalNomad" ->
                "Your remote work and income meet the requirements for the Digital Nomad visa.";
            case "NonLucrative" ->
                "With your current income and no in-person work, the Non-Lucrative visa is recommended.";
            default ->
                "We recommend this visa based on your information.";
        };
    }

    @Override
    public List<SimulationResponseDTO> getSimulationsForLoggedUser() {

        User user = getLoggedUser();

        List<Simulation> simulations = simulationRepository.findByUserId(user.getId());

        return simulations.stream()
                .map(sim -> {
                    SimulationResponseDTO dto = simulationMapper.toDTO(sim);
                    dto.setMessage(determineMessage(sim.getVisa().getType()));
                    return dto;
                })
                .toList();
    }

    @Override
    public void deleteSimulationById(Long id) {
        User user = getLoggedUser();

        Simulation sim = simulationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Simulation not found"));

        if (!sim.getUser().getId().equals(user.getId())) {
            throw new ForbiddenException("You cannot delete this simulation.");
        }

        simulationRepository.delete(sim);
    }
}
