package com.project.HubMigrante.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import com.project.HubMigrante.entity.Visa;
import com.project.HubMigrante.exception.NotFoundException;
import com.project.HubMigrante.repository.VisaRepository;
import com.project.HubMigrante.service.visa.VisaServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class VisaServiceImplTest {

    @Mock
    private VisaRepository visaRepository;

    @InjectMocks
    private VisaServiceImpl visaService;

    private Visa visa;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        visa = new Visa();
        visa.setId(1L);
        visa.setType("Work");
    }

    @Test
    void testGetAllVisas() {
        when(visaRepository.findAll()).thenReturn(List.of(visa));

        List<Visa> result = visaService.findAll();

        assertEquals(1, result.size());
        assertEquals("Work", result.get(0).getType());
        verify(visaRepository).findAll();
    }

    @Test
    void testGetVisaById_Success() {
        when(visaRepository.findById(1L)).thenReturn(Optional.of(visa));

        Visa result = visaService.findById(1L);

        assertNotNull(result);
        assertEquals("Work", result.getType());
        verify(visaRepository).findById(1L);
    }

    @Test
    void testGetVisaById_NotFound() {
        when(visaRepository.findById(1L)).thenReturn(Optional.empty());

        NotFoundException ex = assertThrows(
                NotFoundException.class,
                () -> visaService.findById(1L)
        );

        assertEquals("Visa not found", ex.getMessage());
    }
     
}
