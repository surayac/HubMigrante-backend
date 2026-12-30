package com.project.HubMigrante.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.HubMigrante.dto.request.UserRequestDTO;
import com.project.HubMigrante.dto.request.UserUpdateDTO;
import com.project.HubMigrante.dto.response.UserResponseDTO;
import com.project.HubMigrante.entity.User;
import com.project.HubMigrante.exception.UnauthorizedException;
import com.project.HubMigrante.security.JwtService;
import com.project.HubMigrante.service.user.UserService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
class UserControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @MockBean
        private UserService userService;

        @MockBean
        private JwtService jwtService;

        @Autowired
        private ObjectMapper objectMapper;

        @Test
        void testCreateUser() throws Exception {

                UserRequestDTO req = new UserRequestDTO();
                req.setName("John");
                req.setEmail("john@test.com");
                req.setPassword("12345678");

                UserResponseDTO resp = new UserResponseDTO();
                resp.setId(1L);
                resp.setName("John");
                resp.setEmail("john@test.com");

                when(userService.addUser(any(UserRequestDTO.class))).thenReturn(resp);

                mockMvc.perform(
                                post("/api/v1/users")
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(objectMapper.writeValueAsString(req)))
                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.id").value(1))
                                .andExpect(jsonPath("$.name").value("John"))
                                .andExpect(jsonPath("$.email").value("john@test.com"));
        }

        @Test
        void testGetAllUsers() throws Exception {

                UserResponseDTO u1 = new UserResponseDTO();
                u1.setId(1L);
                u1.setName("User1");
                u1.setEmail("u1@test.com");

                UserResponseDTO u2 = new UserResponseDTO();
                u2.setId(2L);
                u2.setName("User2");
                u2.setEmail("u2@test.com");

                List<UserResponseDTO> list = Arrays.asList(u1, u2);

                when(userService.getAllUsers()).thenReturn(list);

                mockMvc.perform(get("/api/v1/users"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.length()").value(2));
        }

        @Test
        void testGetUserById() throws Exception {

                UserResponseDTO resp = new UserResponseDTO();
                resp.setId(1L);
                resp.setName("User1");
                resp.setEmail("u1@test.com");

                when(userService.getUserById(1L)).thenReturn(resp);

                mockMvc.perform(get("/api/v1/users/1"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(1));
        }

        @Test
        void testGetCurrentUser() throws Exception {

                Authentication auth = mock(Authentication.class);
                when(auth.getName()).thenReturn("u1@test.com");

                User user = new User();
                user.setId(1L);
                user.setEmail("u1@test.com");
                user.setName("User1");

                UserResponseDTO resp = new UserResponseDTO();
                resp.setId(1L);
                resp.setEmail("u1@test.com");
                resp.setName("User1");

                when(userService.findByEmail("u1@test.com")).thenReturn(user);
                when(userService.toResponse(user)).thenReturn(resp);

                mockMvc.perform(
                                get("/api/v1/users/me").principal(auth))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.email").value("u1@test.com"));
        }

        @Test
        void testUpdateCurrentUser() throws Exception {

                Authentication auth = mock(Authentication.class);
                when(auth.getName()).thenReturn("u1@test.com");

                UserUpdateDTO dto = new UserUpdateDTO();
                dto.setName("Updated");
                dto.setEmail("updated@test.com");
                dto.setPassword("newpassword");

                UserResponseDTO resp = new UserResponseDTO();
                resp.setId(1L);
                resp.setName("Updated");
                resp.setEmail("updated@test.com");

                when(userService.updateCurrentUser(eq("u1@test.com"), any(UserUpdateDTO.class)))
                                .thenReturn(resp);

                mockMvc.perform(
                                put("/api/v1/users/me")
                                                .principal(auth)
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(objectMapper.writeValueAsString(dto)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.name").value("Updated"))
                                .andExpect(jsonPath("$.email").value("updated@test.com"));
        }

        @Test
        void testDeleteCurrentUser() throws Exception {

                Authentication auth = mock(Authentication.class);
                when(auth.getName()).thenReturn("u1@test.com");

                doNothing().when(userService).deleteCurrentUser("u1@test.com");

                mockMvc.perform(
                                delete("/api/v1/users/me").principal(auth))
                                .andExpect(status().isNoContent());
        }

        @Test
        void testCreateUser_PasswordTooShort() throws Exception {

                UserRequestDTO req = new UserRequestDTO();
                req.setName("John");
                req.setEmail("john@test.com");
                req.setPassword("1234567");

                mockMvc.perform(
                                post("/api/v1/users")
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(objectMapper.writeValueAsString(req)))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.errors[0]")
                                                .value("Password must be between 8 and 72 characters"));

                verify(userService, never()).addUser(any());
        }

        @Test
        void testCreateUser_LongPasswordAccepted() throws Exception {

                UserRequestDTO req = new UserRequestDTO();
                req.setName("John");
                req.setEmail("john@test.com");
                req.setPassword("a much longer passphrase");

                when(userService.addUser(any(UserRequestDTO.class))).thenReturn(new UserResponseDTO());

                mockMvc.perform(
                                post("/api/v1/users")
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(objectMapper.writeValueAsString(req)))
                                .andExpect(status().isCreated());
        }

        @Test
        void testUpdateCurrentUser_PasswordTooShort() throws Exception {

                Authentication auth = mock(Authentication.class);
                when(auth.getName()).thenReturn("u1@test.com");

                UserUpdateDTO dto = new UserUpdateDTO();
                dto.setPassword("short");

                mockMvc.perform(
                                put("/api/v1/users/me")
                                                .principal(auth)
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(objectMapper.writeValueAsString(dto)))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.errors[0]")
                                                .value("Password must be between 8 and 72 characters"));

                verify(userService, never()).updateCurrentUser(any(), any());
        }

        @Test
        void testUpdateCurrentUser_WithoutPassword() throws Exception {

                Authentication auth = mock(Authentication.class);
                when(auth.getName()).thenReturn("u1@test.com");

                UserUpdateDTO dto = new UserUpdateDTO();
                dto.setName("Updated");

                UserResponseDTO resp = new UserResponseDTO();
                resp.setEmail("u1@test.com");

                when(userService.updateCurrentUser(eq("u1@test.com"), any(UserUpdateDTO.class)))
                                .thenReturn(resp);

                mockMvc.perform(
                                put("/api/v1/users/me")
                                                .principal(auth)
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(objectMapper.writeValueAsString(dto)))
                                .andExpect(status().isOk());
        }

        @Test
        void testUpdateCurrentUser_EmailChangedReturnsNewToken() throws Exception {

                Authentication auth = mock(Authentication.class);
                when(auth.getName()).thenReturn("old@test.com");

                UserUpdateDTO dto = new UserUpdateDTO();
                dto.setEmail("new@test.com");

                UserResponseDTO resp = new UserResponseDTO();
                resp.setId(1L);
                resp.setName("Ana");
                resp.setEmail("new@test.com");

                when(userService.updateCurrentUser(eq("old@test.com"), any(UserUpdateDTO.class))).thenReturn(resp);
                when(jwtService.createToken(eq("new@test.com"), anyList())).thenReturn("new-token");

                mockMvc.perform(
                                put("/api/v1/users/me")
                                                .principal(auth)
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(objectMapper.writeValueAsString(dto)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.email").value("new@test.com"))
                                .andExpect(jsonPath("$.token").value("new-token"));
        }

        @Test
        void testUpdateCurrentUser_SameEmailReturnsNoToken() throws Exception {

                Authentication auth = mock(Authentication.class);
                when(auth.getName()).thenReturn("ana@test.com");

                UserUpdateDTO dto = new UserUpdateDTO();
                dto.setName("Ana María");
                dto.setEmail("ana@test.com");

                UserResponseDTO resp = new UserResponseDTO();
                resp.setId(1L);
                resp.setName("Ana María");
                resp.setEmail("ana@test.com");

                when(userService.updateCurrentUser(eq("ana@test.com"), any(UserUpdateDTO.class))).thenReturn(resp);

                mockMvc.perform(
                                put("/api/v1/users/me")
                                                .principal(auth)
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(objectMapper.writeValueAsString(dto)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.token").doesNotExist());

                verify(jwtService, never()).createToken(any(), any());
        }

        @Test
        void testGetCurrentUser_AccountGone() throws Exception {

                Authentication auth = mock(Authentication.class);
                when(auth.getName()).thenReturn("gone@test.com");

                when(userService.findByEmail("gone@test.com"))
                                .thenThrow(new UnauthorizedException("Your session is no longer valid. Please log in again."));

                mockMvc.perform(get("/api/v1/users/me").principal(auth))
                                .andExpect(status().isUnauthorized())
                                .andExpect(jsonPath("$.message")
                                                .value("Your session is no longer valid. Please log in again."));
        }
}
