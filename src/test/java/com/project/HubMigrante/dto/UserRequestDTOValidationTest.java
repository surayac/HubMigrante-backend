package com.project.HubMigrante.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.project.HubMigrante.dto.request.UserRequestDTO;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class UserRequestDTOValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setupValidatorInstance() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testValidDTO() {
        UserRequestDTO dto = new UserRequestDTO();
        dto.setName("John");
        dto.setEmail("john@test.com");
        dto.setPassword("123456");

        Set<ConstraintViolation<UserRequestDTO>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    void testNameIsMandatory() {
        UserRequestDTO dto = new UserRequestDTO();
        dto.setEmail("john@test.com");
        dto.setPassword("123456");

        Set<ConstraintViolation<UserRequestDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());

        assertTrue(
                violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Name is mandatory"))
        );
    }

    @Test
    void testEmailIsMandatory() {
        UserRequestDTO dto = new UserRequestDTO();
        dto.setName("John");
        dto.setPassword("123456");

        Set<ConstraintViolation<UserRequestDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());

        assertTrue(
                violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Email is mandatory"))
        );
    }

    @Test
    void testEmailInvalidFormat() {
        UserRequestDTO dto = new UserRequestDTO();
        dto.setName("John");
        dto.setEmail("invalid-email");
        dto.setPassword("123456");

        Set<ConstraintViolation<UserRequestDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());

        assertTrue(
                violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Invalid format"))
        );
    }

    @Test
    void testPasswordIsMandatory() {
        UserRequestDTO dto = new UserRequestDTO();
        dto.setName("John");
        dto.setEmail("john@test.com");

        Set<ConstraintViolation<UserRequestDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());

        assertTrue(
                violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Password is mandatory"))
        );
    }
}
