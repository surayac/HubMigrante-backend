package com.project.HubMigrante.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.HubMigrante.entity.Simulation;

public interface SimulationRepository extends JpaRepository<Simulation, Long> {

    List<Simulation> findByUserId(Long userId);

}
