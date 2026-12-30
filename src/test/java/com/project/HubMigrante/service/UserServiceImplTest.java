package com.project.HubMigrante.service;

import com.project.HubMigrante.dto.request.UserRequestDTO;
import com.project.HubMigrante.dto.request.UserUpdateDTO;
import com.project.HubMigrante.dto.response.UserResponseDTO;
import com.project.HubMigrante.entity.User;
import com.project.HubMigrante.exception.NotFoundException;
import com.project.HubMigrante.exception.UnauthorizedException;
import com.project.HubMigrante.mapper.UserMapper;
import com.project.HubMigrante.repository.UserRepository;
import com.project.HubMigrante.security.UserDetail;
import com.project.HubMigrante.service.user.UserServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;


    @Test
    void testAddUser() {

        UserRequestDTO req = new UserRequestDTO();
        req.setName("John");
        req.setEmail("john@test.com");
        req.setPassword("123");

        User entity = new User();
        entity.setEmail("john@test.com");

        User saved = new User();
        saved.setId(1L);
        saved.setEmail("john@test.com");

        UserResponseDTO resp = new UserResponseDTO();
        resp.setId(1L);
        resp.setEmail("john@test.com");

        when(userMapper.toEntity(req)).thenReturn(entity);
        when(passwordEncoder.encode("123")).thenReturn("encodedPwd");
        when(userRepository.save(entity)).thenReturn(saved);
        when(userMapper.toResponse(saved)).thenReturn(resp);

        UserResponseDTO result = userService.addUser(req);

        assertEquals(1L, result.getId());
        verify(passwordEncoder).encode("123");
        verify(userRepository).save(entity);
    }


    @Test
    void testGetAllUsers() {

        User u1 = new User();
        User u2 = new User();

        when(userRepository.findAll()).thenReturn(Arrays.asList(u1, u2));
        when(userMapper.toResponse(any(User.class))).thenReturn(new UserResponseDTO());

        List<UserResponseDTO> result = userService.getAllUsers();

        assertEquals(2, result.size());
        verify(userRepository).findAll();
    }


    @Test
    void testGetUserById() {

        User user = new User();
        user.setId(1L);

        UserResponseDTO resp = new UserResponseDTO();
        resp.setId(1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userMapper.toResponse(user)).thenReturn(resp);

        UserResponseDTO result = userService.getUserById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void testGetUserById_NotFound() {

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.getUserById(1L));
    }

    @Test
    void testUpdateUser() {

        UserRequestDTO dto = new UserRequestDTO();
        dto.setName("Updated");
        dto.setEmail("upd@test.com");
        dto.setPassword("newpass");

        User existing = new User();
        existing.setId(1L);

        User updated = new User();
        updated.setId(1L);

        UserResponseDTO resp = new UserResponseDTO();
        resp.setId(1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(existing));
        doNothing().when(userMapper).updateEntityFromRequest(dto, existing);
        when(passwordEncoder.encode("newpass")).thenReturn("encoded");
        when(userRepository.save(existing)).thenReturn(updated);
        when(userMapper.toResponse(updated)).thenReturn(resp);

        UserResponseDTO result = userService.updateUser(1L, dto);

        assertEquals(1L, result.getId());
        verify(passwordEncoder).encode("newpass");
        verify(userRepository).save(existing);
    }

    @Test
    void testUpdateUser_NotFound() {

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.updateUser(1L, new UserRequestDTO()));
    }


    @Test
    void testDeleteUser() {

        when(userRepository.existsById(1L)).thenReturn(true);

        userService.deleteUser(1L);

        verify(userRepository).deleteById(1L);
    }

    @Test
    void testDeleteUser_NotFound() {

        when(userRepository.existsById(1L)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> userService.deleteUser(1L));
    }


    @Test
    void testLoadUserByUsername() {

        User user = new User();
        user.setEmail("test@test.com");

        when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(user));

        UserDetail details = (UserDetail) userService.loadUserByUsername("test@test.com");

        assertEquals("test@test.com", details.getUsername());
    }

    @Test
    void testLoadUserByUsername_NotFound() {

        when(userRepository.findByEmail("unknown@test.com"))
                .thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class,
                () -> userService.loadUserByUsername("unknown@test.com"));
    }

    @Test
    void testFindByEmail() {

        User user = new User();
        user.setEmail("test@test.com");

        when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(user));

        User result = userService.findByEmail("test@test.com");

        assertEquals("test@test.com", result.getEmail());
    }

    @Test
    void testFindByEmail_NotFound() {

        when(userRepository.findByEmail("no@test.com")).thenReturn(Optional.empty());

        assertThrows(UnauthorizedException.class, () -> userService.findByEmail("no@test.com"));
    }

    @Test
    void testUpdateCurrentUser_AccountGone() {

        when(userRepository.findByEmail("gone@test.com")).thenReturn(Optional.empty());

        assertThrows(UnauthorizedException.class,
                () -> userService.updateCurrentUser("gone@test.com", new UserUpdateDTO()));
    }

    @Test
    void testDeleteCurrentUser_AccountGone() {

        when(userRepository.findByEmail("gone@test.com")).thenReturn(Optional.empty());

        assertThrows(UnauthorizedException.class, () -> userService.deleteCurrentUser("gone@test.com"));
    }


    @Test
    void testToResponse() {

        User user = new User();
        UserResponseDTO resp = new UserResponseDTO();

        when(userMapper.toResponse(user)).thenReturn(resp);

        UserResponseDTO result = userService.toResponse(user);

        assertEquals(resp, result);
    }
}
