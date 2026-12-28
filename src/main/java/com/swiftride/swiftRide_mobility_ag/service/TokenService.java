package com.swiftride.swiftRide_mobility_ag.service;

import com.swiftride.swiftRide_mobility_ag.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class TokenService {
    private final JwtEncoder encoder;
    private final long ttlDays;

    public TokenService(JwtEncoder encoder, @Value("${app.jwt.ttl-days}") long ttlDays) {
        this.encoder = encoder;
        this.ttlDays = ttlDays;
    }

    public String issue(User user) {
        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("swiftride")
                .issuedAt(now)
                .expiresAt(now.plus(ttlDays, ChronoUnit.DAYS))
                .subject(String.valueOf(user.getId()))
                .claim("role", user.getRole().toLowerCase())
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        return encoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }
}