package com.project.HubMigrante.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.auth0.jwt.exceptions.JWTVerificationException;

class JwtServiceTest {

    private static final String SECRET = "test-secret-test-secret-test-secret-test-secret-test-secret-1234";

    @Test
    void acceptsItsOwnTokens() {
        JwtService jwtService = new JwtService(SECRET);

        String token = jwtService.createToken("ana@example.com", List.of("USER"));

        assertThat(jwtService.verify(token).getSubject()).isEqualTo("ana@example.com");
    }

    @Test
    void rejectsTokensSignedWithAnotherSecret() {
        String token = new JwtService(SECRET).createToken("ana@example.com", List.of("USER"));
        JwtService otherServer = new JwtService(SECRET.replace("test", "prod"));

        assertThatThrownBy(() -> otherServer.verify(token)).isInstanceOf(JWTVerificationException.class);
    }

    @Test
    void refusesToStartWithAShortSecret() {
        assertThatThrownBy(() -> new JwtService("too-short"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("JWT_SECRET");
    }
}
