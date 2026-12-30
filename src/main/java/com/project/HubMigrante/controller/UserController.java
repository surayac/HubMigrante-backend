package com.project.HubMigrante.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import com.project.HubMigrante.dto.request.UserRequestDTO;
import com.project.HubMigrante.dto.request.UserUpdateDTO;
import com.project.HubMigrante.dto.response.UpdatedUserResponseDTO;
import com.project.HubMigrante.dto.response.UserResponseDTO;
import com.project.HubMigrante.entity.User;
import com.project.HubMigrante.security.JwtService;
import com.project.HubMigrante.service.user.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor

public class UserController {

    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.addUser(user));
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);
        return ResponseEntity.ok(userService.toResponse(user));
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponseDTO> updateCurrentUser(
            Authentication authentication,
            @Valid @RequestBody UserUpdateDTO dto) {

        String email = authentication.getName();
        UserResponseDTO updated = userService.updateCurrentUser(email, dto);

        if (updated.getEmail().equals(email)) {
            return ResponseEntity.ok(updated);
        }

        // The token names the user by email, so the old one stops working once the email changes.
        List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        String token = jwtService.createToken(updated.getEmail(), roles);
        return ResponseEntity.ok(new UpdatedUserResponseDTO(updated, token));
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteCurrentUser(Authentication auth) {
        userService.deleteCurrentUser(auth.getName());
        return ResponseEntity.noContent().build();
    }
}
