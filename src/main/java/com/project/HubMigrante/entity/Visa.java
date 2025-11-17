package com.project.HubMigrante.entity;

import java.util.List;
import java.util.ArrayList;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "visas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Visa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String type;

    @Builder.Default
    @OneToMany(mappedBy = "visa")
    private List<Simulation> simulations = new ArrayList<>();
}
