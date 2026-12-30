package com.project.HubMigrante.service.visa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.HubMigrante.entity.Visa;
import com.project.HubMigrante.exception.NotFoundException;
import com.project.HubMigrante.repository.VisaRepository;

@Service
public class VisaServiceImpl implements VisaService {

    @Autowired
    private VisaRepository visaRepository;

    @Override
    public List<Visa> findAll() {
        return visaRepository.findAll();
    }

    @Override
    public Visa findById(Long id) {
        return visaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Visa not found"));
    }

}
