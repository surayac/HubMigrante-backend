package com.project.HubMigrante.service.user;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;

import com.project.HubMigrante.dto.request.UserRequestDTO;
import com.project.HubMigrante.dto.response.UserResponseDTO;
import com.project.HubMigrante.entity.User;

public interface UserService {
    UserResponseDTO addUser(UserRequestDTO user);
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO getUserById(Long id);
    void deleteUser(Long id);
    UserDetails loadUserByUsername(String username);
    User findByEmail(String email);
    UserResponseDTO toResponse(User user);
    UserResponseDTO updateUser(Long id, UserRequestDTO dto);
}