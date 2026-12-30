package com.project.HubMigrante.security;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

@Component
public class JwtService {

    private static final Duration TOKEN_LIFETIME = Duration.ofHours(1);
    // HMAC-SHA512 wants a key at least as long as its 512-bit output.
    private static final int MIN_SECRET_BYTES = 64;

    private final Algorithm algorithm;

    public JwtService(@Value("${jwt.secret}") String secret) {
        if (secret == null || secret.getBytes(StandardCharsets.UTF_8).length < MIN_SECRET_BYTES) {
            throw new IllegalStateException("JWT_SECRET must be at least " + MIN_SECRET_BYTES + " characters long.");
        }
        this.algorithm = Algorithm.HMAC512(secret);
    }

    public String createToken(String email, List<String> roles) {
        return JWT.create()
                .withSubject(email)
                .withClaim("roles", roles)
                .withExpiresAt(new Date(System.currentTimeMillis() + TOKEN_LIFETIME.toMillis()))
                .sign(algorithm);
    }

    public DecodedJWT verify(String token) {
        return JWT.require(algorithm).build().verify(token);
    }
}
