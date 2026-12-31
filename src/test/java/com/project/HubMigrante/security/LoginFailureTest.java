package com.project.HubMigrante.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.project.HubMigrante.security.filter.JWTAuthentication;

class LoginFailureTest {

    private CustomAuthenticationManager authenticationManager;
    private JWTAuthentication filter;

    @BeforeEach
    void setUp() {
        authenticationManager = mock(CustomAuthenticationManager.class);
        filter = new JWTAuthentication(authenticationManager, new JwtService("test-secret-test-secret-test-secret-test-secret-test-secret-1234"));
        filter.setFilterProcessesUrl("/login");
    }

    private MockHttpServletResponse login(String body) throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/login");
        request.setServletPath("/login");
        request.setContentType("application/json");
        request.setContent(body.getBytes());
        MockHttpServletResponse response = new MockHttpServletResponse();
        filter.doFilter(request, response, new MockFilterChain());
        return response;
    }

    @Test
    void wrongPasswordReturns401() throws Exception {
        when(authenticationManager.authenticate(any())).thenThrow(new BadCredentialsException("credenciales inválidas"));

        MockHttpServletResponse response = login("{\"email\":\"ana@example.com\",\"password\":\"wrong\"}");

        assertThat(response.getStatus()).isEqualTo(401);
    }

    @Test
    void unknownEmailLooksTheSameAsAWrongPassword() throws Exception {
        when(authenticationManager.authenticate(any())).thenThrow(new BadCredentialsException("credenciales inválidas"));
        MockHttpServletResponse wrongPassword = login("{\"email\":\"ana@example.com\",\"password\":\"wrong\"}");

        reset(authenticationManager);
        when(authenticationManager.authenticate(any())).thenThrow(new UsernameNotFoundException("Email not registered"));
        MockHttpServletResponse unknownEmail = login("{\"email\":\"nobody@example.com\",\"password\":\"wrong\"}");

        assertThat(unknownEmail.getStatus()).isEqualTo(401);
        assertThat(unknownEmail.getContentAsString()).isEqualTo(wrongPassword.getContentAsString());
    }

    @Test
    void unreadableBodyReturns401() throws Exception {
        MockHttpServletResponse response = login("not json");

        assertThat(response.getStatus()).isEqualTo(401);
    }
}
