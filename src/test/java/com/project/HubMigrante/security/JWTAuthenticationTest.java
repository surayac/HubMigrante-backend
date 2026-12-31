package com.project.HubMigrante.security;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import com.auth0.jwt.JWT;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.HubMigrante.security.filter.JWTAuthentication;

class JWTAuthenticationTest {

    @Test
    void issuedTokenLastsOneHour() throws Exception {
        JWTAuthentication filter = new JWTAuthentication(null, new JwtService("test-secret-test-secret-test-secret-test-secret-test-secret-1234"));
        MockHttpServletResponse response = new MockHttpServletResponse();
        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                "ana@example.com", null, List.of(new SimpleGrantedAuthority("ROLE_USER")));

        Instant before = Instant.now();
        filter.successfulAuthentication(new MockHttpServletRequest(), response, null, auth);

        String token = new ObjectMapper().readTree(response.getContentAsString()).get("token").asText();
        Instant expiresAt = JWT.decode(token).getExpiresAtAsInstant();

        assertThat(Duration.between(before, expiresAt))
                .isBetween(Duration.ofMinutes(59), Duration.ofMinutes(61));
    }
}
