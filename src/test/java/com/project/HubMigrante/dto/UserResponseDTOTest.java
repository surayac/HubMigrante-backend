package com.project.HubMigrante.dto;

import org.junit.jupiter.api.Test;

import com.project.HubMigrante.dto.response.UserResponseDTO;

import static org.junit.jupiter.api.Assertions.*;

class UserResponseDTOTest {

    @Test
    void testOverwriteFields() {
        UserResponseDTO dto = new UserResponseDTO();

        dto.setId(1L);
        dto.setName("John");
        dto.setEmail("john@test.com");

        dto.setId(2L);
        dto.setName("Maria");
        dto.setEmail("maria@test.com");

        assertEquals(2L, dto.getId());
        assertEquals("Maria", dto.getName());
        assertEquals("maria@test.com", dto.getEmail());
    }

    @Test
    void testDefaultValues() {
        UserResponseDTO dto = new UserResponseDTO();

        assertNull(dto.getId());
        assertNull(dto.getName());
        assertNull(dto.getEmail());
    }
}
