package com.project.HubMigrante.seeder;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.project.HubMigrante.entity.Visa;
import com.project.HubMigrante.repository.VisaRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j //adiciona automaticamente um logger (anotacao do lombokk)
public class DatabaseSeeder implements CommandLineRunner {
    private final VisaRepository visaRepository;

    @Override
    public void run(String... args) {

        if (visaRepository.count() == 0) {
            
            visaRepository.save(Visa.builder().type("Study").build());
            visaRepository.save(Visa.builder().type("Work").build());
            visaRepository.save(Visa.builder().type("DigitalNomad").build());
            visaRepository.save(Visa.builder().type("NonLucrative").build());

            log.info("Visa types successfully inserted.");
        } else {
            log.info("Visa table already has visa types. Seeder won't be executed.");
        }
    }
}
