package com.project.HubMigrante.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.HubMigrante.entity.Visa;
import com.project.HubMigrante.service.visa.VisaService;

@RestController
@RequestMapping("/api/v1/visas")
public class VisaController {

    @Autowired
    private VisaService visaService;

    @GetMapping
    public List<Visa> getAllVisas() {
        return visaService.findAll();
    }
}