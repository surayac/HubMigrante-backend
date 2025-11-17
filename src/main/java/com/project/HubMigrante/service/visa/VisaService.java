package com.project.HubMigrante.service.visa;

import java.util.List;

import com.project.HubMigrante.entity.Visa;

public interface VisaService {

    List<Visa> findAll();

    Visa findById(Long id);
}
