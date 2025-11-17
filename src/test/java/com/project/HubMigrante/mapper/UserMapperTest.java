package com.project.HubMigrante.mapper;

import com.project.HubMigrante.dto.request.UserRequestDTO;
import com.project.HubMigrante.dto.response.UserResponseDTO;
import com.project.HubMigrante.entity.User;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    private final UserMapper mapper = Mappers.getMapper(UserMapper.class);

    // -------------------- toEntity -------------------------------
    @Test
    void testToEntity() {
        UserRequestDTO dto = new UserRequestDTO();
        dto.setName("John");
        dto.setEmail("john@test.com");
        dto.setPassword("123");

        User entity = mapper.toEntity(dto);

        assertNull(entity.getId()); // id deve ser ignorado
        assertEquals("John", entity.getName());
        assertEquals("john@test.com", entity.getEmail());
        assertEquals("123", entity.getPassword());
    }

    // -------------------- toResponse -------------------------------
    @Test
    void testToResponse() {
        User user = new User();
        user.setId(10L);
        user.setName("John");
        user.setEmail("john@test.com");

        UserResponseDTO dto = mapper.toResponse(user);

        assertEquals(10L, dto.getId());
        assertEquals("John", dto.getName());
        assertEquals("john@test.com", dto.getEmail());
    }

    // -------------------- updateEntityFromRequest (full update) ------------------
    @Test
    void testUpdateEntityFromRequest() {
        UserRequestDTO dto = new UserRequestDTO();
        dto.setName("New Name");
        dto.setEmail("new@test.com");
        dto.setPassword("newpass");

        User user = new User();
        user.setId(1L);
        user.setName("Old Name");
        user.setEmail("old@test.com");
        user.setPassword("oldpass");

        mapper.updateEntityFromRequest(dto, user);

        assertEquals(1L, user.getId()); // id deve permanecer
        assertEquals("New Name", user.getName());
        assertEquals("new@test.com", user.getEmail());
        assertEquals("newpass", user.getPassword());
    }

    // -------------------- updateEntityFromRequest (partial update) ---------------
    @Test
    void testUpdateEntityFromRequest_NullPropertiesIgnored() {
        UserRequestDTO dto = new UserRequestDTO();
        dto.setName(null);
        dto.setEmail(null);
        dto.setPassword(null);

        User user = new User();
        user.setId(1L);
        user.setName("Original");
        user.setEmail("original@test.com");
        user.setPassword("oldpass");

        mapper.updateEntityFromRequest(dto, user);

        // deve manter valores originais
        assertEquals(1L, user.getId());
        assertEquals("Original", user.getName());
        assertEquals("original@test.com", user.getEmail());
        assertEquals("oldpass", user.getPassword());
    }
}
