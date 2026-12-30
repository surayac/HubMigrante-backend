package com.project.HubMigrante.security;

import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

@Component
public class JwtService {

    private static final Duration TOKEN_LIFETIME = Duration.ofHours(1);
    private static final Algorithm ALGORITHM = Algorithm.HMAC512("383jdshjd8ADADF$$fsdfs4d.r4fse4frfr");

    public String createToken(String email, List<String> roles) {
        return JWT.create()
                .withSubject(email)
                .withClaim("roles", roles)
                .withExpiresAt(new Date(System.currentTimeMillis() + TOKEN_LIFETIME.toMillis()))
                .sign(ALGORITHM);
    }

    public DecodedJWT verify(String token) {
        return JWT.require(ALGORITHM).build().verify(token);
    }
}
