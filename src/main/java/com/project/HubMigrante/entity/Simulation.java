package com.project.HubMigrante.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="simulations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Simulation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private boolean overEighteen;

    @Column(nullable = false)
    private boolean hasJobOffer;

    @Column(nullable = false)
    private boolean worksRemotely;

    @Column(nullable = false)
    private boolean enrollmentConfirmed;

    @Column(nullable = false)
    private String montlyIncome;

    @Builder.Default
    private LocalDate createdAt = LocalDate.now();

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "visa_id", nullable = false)
    private Visa visa;    
}
