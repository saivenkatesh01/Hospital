
package com.example.auth_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.JwtException;

@SpringBootTest
class JwtDecoderTest {

    @Autowired
    private JwtEncoder jwtEncoder;

    @Autowired
    private JwtDecoder jwtDecoder;

    // Helper method to generate a JWT for testing
    private String generateToken(Instant issuedAt, Instant expiresAt) {

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("auth-service")
                .subject("admin")
                .issuedAt(issuedAt)
                .expiresAt(expiresAt)
                .build();

        JwsHeader header = JwsHeader.with(SignatureAlgorithm.RS256)
                .build();

        return jwtEncoder.encode(
                JwtEncoderParameters.from(header, claims)
        ).getTokenValue();
    }

    @Test
    void shouldDecodeValidToken() {

        Instant now = Instant.now();

        String token = generateToken(
                now,
                now.plus(30, ChronoUnit.MINUTES)
        );

        var decodedJwt = jwtDecoder.decode(token);

        assertEquals("admin", decodedJwt.getSubject());
    }

    @Test
    void shouldRejectTamperedToken() {

        Instant now = Instant.now();

        String token = generateToken(
                now,
                now.plus(30, ChronoUnit.MINUTES)
        );

        String[] parts = token.split("\\.");

        // Modify the signature
        String signature = parts[2];

        char replacement = signature.charAt(0) == 'A' ? 'B' : 'A';

        parts[2] = replacement + signature.substring(1);

        String tamperedToken = String.join(".", parts);

        assertThrows(
                JwtException.class,
                () -> jwtDecoder.decode(tamperedToken)
        );
    }

    @Test
    void shouldRejectExpiredToken() {

        Instant now = Instant.now();

        String token = generateToken(
                now.minus(60, ChronoUnit.MINUTES),
                // now.plus(30, ChronoUnit.MINUTES)
                now.minus(30, ChronoUnit.MINUTES)
               
        );
        

        assertThrows(
                JwtException.class,
                () -> jwtDecoder.decode(token)
        );
    }
}
