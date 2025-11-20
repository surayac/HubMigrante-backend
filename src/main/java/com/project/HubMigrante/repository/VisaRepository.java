package com.project.HubMigrante.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.HubMigrante.entity.Visa;

public interface VisaRepository extends JpaRepository <Visa, Long> {

    Optional<Visa> findByType(String type);

    
}
